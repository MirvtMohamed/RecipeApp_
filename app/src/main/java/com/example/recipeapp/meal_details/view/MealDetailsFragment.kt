package com.example.recipeapp.meal_details.view

import android.annotation.SuppressLint
import android.graphics.Paint
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.example.recipeapp.R
import com.example.recipeapp.base.network.APIClient
import com.example.recipeapp.base.parce_data.Data
import com.example.recipeapp.common.connection.ConnectionViewModel
import com.example.recipeapp.favourite.database.localDataSource.FavLocalDataSourceImp
import com.example.recipeapp.meal_details.repo.DetailRepoImp
import com.example.recipeapp.meal_details.view_model.MealDetailsViewModel
import com.example.recipeapp.meal_details.view_model.MealDetailsViewModelFactory
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerListener
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView
import kotlinx.coroutines.launch

class MealDetailsFragment : Fragment() {

    private var isExpanded = false
    private lateinit var youTubePlayerView: YouTubePlayerView
    private lateinit var youTubePlayer: YouTubePlayer
    private lateinit var playVideoButton: ImageView
    private lateinit var mealDetailsViewModel: MealDetailsViewModel
    private lateinit var connectionViewModel: ConnectionViewModel

    private lateinit var instructionsText: TextView
    private lateinit var showButton: TextView
    private lateinit var backButton: ImageView
    private lateinit var photo: ImageView
    private lateinit var title: TextView
    private lateinit var category: TextView
    private lateinit var favIcon: ImageView
    private lateinit var mealData: Data
    private lateinit var connectionPhoto: ImageView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_meal_details, container, false)
    }

    @SuppressLint("SetTextI18n")
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val args = MealDetailsFragmentArgs.fromBundle(requireArguments())
        mealData = args.data

        mealDetailsViewModel = ViewModelProvider(
            this, MealDetailsViewModelFactory(
                DetailRepoImp(
                    remoteDataSource = APIClient,
                    favLocalDataSource = FavLocalDataSourceImp(view.context)
                )
            )
        )[MealDetailsViewModel::class.java]

        instructionsText = view.findViewById(R.id.detail_instructions)
        photo = view.findViewById(R.id.detail_photo)
        title = view.findViewById(R.id.detail_title)
        category = view.findViewById(R.id.detail_category_text)
        showButton = view.findViewById(R.id.detail_toggle_instructions)
        backButton = view.findViewById(R.id.detail_back_icon)
        favIcon = view.findViewById(R.id.favIcon)
        showButton.paintFlags = Paint.UNDERLINE_TEXT_FLAG

        title.text = mealData.title
        instructionsText.text = mealData.instructions
        category.text = mealData.category
        Glide.with(view.context).load(mealData.image)
            .apply(
                RequestOptions().error(R.drawable.baseline_wifi_tethering_error_24)
                    .placeholder(R.drawable.baseline_downloading_24)
            ).into(photo)

        //for show more / show less toggle
        val originalText = instructionsText.text.toString()
        val truncatedText = mealDetailsViewModel.getTruncatedText(originalText)

        instructionsText.text = truncatedText
        checkLines(originalText)

        showButton.setOnClickListener {
            isExpanded = !isExpanded
            updateTextView(originalText)
        }

        backButton.setOnClickListener {
            findNavController().popBackStack()
        }

        //adding a youtube video
        playVideoButton = view.findViewById(R.id.detail_play_button)
        youTubePlayerView = view.findViewById(R.id.youtube_player_view)
        lifecycle.addObserver(youTubePlayerView)
        youtubePlayer()

        //for check on connection
        connectionPhoto = view.findViewById(R.id.detail_connection_error)
        connectionViewModel = ViewModelProvider(this)[ConnectionViewModel::class.java]
        connectionViewModel.connectionLiveData.observe(requireActivity()){isConnected ->
            if(isConnected){
                playVideoButton.visibility = View.VISIBLE
                connectionPhoto.visibility = View.GONE
            }else{
                playVideoButton.visibility = View.GONE
                connectionPhoto.visibility = View.VISIBLE
            }
        }

        //to load the video
        playVideoButton.setOnClickListener {
            if (::youTubePlayer.isInitialized) {
                playVideoButton.visibility = View.GONE
                youTubePlayerView.visibility = View.VISIBLE
                val videoId = mealDetailsViewModel.getVideoIdFromURL(mealData.strYoutube)
                youTubePlayer.loadVideo(videoId, 0f)
            } else {
                Toast.makeText(
                    context,
                    "The video isn't ready yet. Please try again or check your connection.",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        //check this meal is favourite or not for fav icon
        lifecycleScope.launch {
            val isExist = mealDetailsViewModel.isMealExist(mealData.userEmail, mealData.mealId)
            if (isExist)
                favIcon.setImageResource(R.drawable.baseline_favorite_24)
        }

        //handle add to favourite and delete from it
        favIcon.setOnClickListener {
            lifecycleScope.launch {
                val isExist = mealDetailsViewModel.isMealExist(mealData.userEmail, mealData.mealId)
                val clicked = mealDetailsViewModel.onFavIconClicked(isExist, mealData, view.context)
                if (clicked) {
                    favIcon.setImageResource(R.drawable.baseline_favorite_border_24)
                } else {
                    favIcon.setImageResource(R.drawable.baseline_favorite_24)
                }
            }
        }

    }

    @SuppressLint("SetTextI18n")
    private fun updateTextView(originalText: String) {
        if (isExpanded) {
            instructionsText.text = originalText
            showButton.text = getString(R.string.show_less)
        } else {
            instructionsText.text = mealDetailsViewModel.getTruncatedText(originalText)
            showButton.text = getString(R.string.show_more)
        }
    }

    private fun checkLines(originalText: String) {
        if (originalText.lines().size > 1) {
            showButton.text = getString(R.string.show_more)
        } else {
            showButton.visibility = View.GONE
        }
    }

    private fun youtubePlayer() {
        youTubePlayerView.addYouTubePlayerListener(object : YouTubePlayerListener {
            override fun onApiChange(youTubePlayer: YouTubePlayer) {}

            override fun onCurrentSecond(youTubePlayer: YouTubePlayer, second: Float) {}

            override fun onError(
                youTubePlayer: YouTubePlayer,
                error: PlayerConstants.PlayerError
            ) {
            }

            override fun onPlaybackQualityChange(
                youTubePlayer: YouTubePlayer,
                playbackQuality: PlayerConstants.PlaybackQuality
            ) {
            }

            override fun onPlaybackRateChange(
                youTubePlayer: YouTubePlayer,
                playbackRate: PlayerConstants.PlaybackRate
            ) {
            }

            override fun onReady(youTubePlayer: YouTubePlayer) {
                this@MealDetailsFragment.youTubePlayer = youTubePlayer
            }

            override fun onStateChange(
                youTubePlayer: YouTubePlayer,
                state: PlayerConstants.PlayerState
            ) {
            }

            override fun onVideoDuration(youTubePlayer: YouTubePlayer, duration: Float) {}

            override fun onVideoId(youTubePlayer: YouTubePlayer, videoId: String) {}

            override fun onVideoLoadedFraction(
                youTubePlayer: YouTubePlayer,
                loadedFraction: Float
            ) {
            }
        })
    }
}