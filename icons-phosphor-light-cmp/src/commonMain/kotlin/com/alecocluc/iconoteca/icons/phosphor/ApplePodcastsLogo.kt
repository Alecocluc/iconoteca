package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ApplePodcastsLogo: ImageVector
    get() {
        if (_ApplePodcastsLogo != null) {
            return _ApplePodcastsLogo!!
        }
        _ApplePodcastsLogo = ImageVector.Builder(
            name = "ApplePodcastsLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(151f, 139.2f)
                arcToRelative(30f, 30f, 0f, true, false, -46.06f, 0f)
                arcToRelative(22.14f, 22.14f, 0f, false, false, -10.35f, 7.39f)
                arcToRelative(21.68f, 21.68f, 0f, false, false, -3.94f, 18.77f)
                lineToRelative(12.18f, 48f)
                arcTo(22.17f, 22.17f, 0f, false, false, 124.44f, 230f)
                horizontalLineToRelative(7.12f)
                arcToRelative(22.17f, 22.17f, 0f, false, false, 21.58f, -16.64f)
                lineToRelative(12.18f, -48f)
                arcToRelative(21.68f, 21.68f, 0f, false, false, -3.94f, -18.77f)
                arcTo(22.14f, 22.14f, 0f, false, false, 151f, 139.2f)
                close()
                moveTo(128f, 102f)
                arcToRelative(18f, 18f, 0f, true, true, -18f, 18f)
                arcTo(18f, 18f, 0f, false, true, 128f, 102f)
                close()
                moveToRelative(25.69f, 60.4f)
                lineToRelative(-12.18f, 48f)
                arcToRelative(10.19f, 10.19f, 0f, false, true, -9.95f, 7.6f)
                horizontalLineToRelative(-7.12f)
                arcToRelative(10.19f, 10.19f, 0f, false, true, -10f, -7.6f)
                lineToRelative(-12.18f, -48f)
                arcToRelative(9.75f, 9.75f, 0f, false, true, 1.78f, -8.44f)
                arcToRelative(10.25f, 10.25f, 0f, false, true, 8.16f, -4f)
                horizontalLineToRelative(31.5f)
                arcToRelative(10.25f, 10.25f, 0f, false, true, 8.16f, 4f)
                arcTo(9.75f, 9.75f, 0f, false, true, 153.69f, 162.4f)
                close()
                moveTo(186f, 128f)
                arcTo(58f, 58f, 0f, true, false, 71.83f, 142.5f)
                arcToRelative(6f, 6f, 0f, false, true, -11.62f, 3f)
                arcToRelative(70f, 70f, 0f, true, true, 135.58f, 0f)
                arcTo(6f, 6f, 0f, false, true, 190f, 150f)
                arcToRelative(5.93f, 5.93f, 0f, false, true, -1.5f, -0.19f)
                arcToRelative(6f, 6f, 0f, false, true, -4.32f, -7.31f)
                arcTo(57.86f, 57.86f, 0f, false, false, 186f, 128f)
                close()
                moveToRelative(44f, 0f)
                arcToRelative(101.88f, 101.88f, 0f, false, true, -45.59f, 85f)
                arcToRelative(6f, 6f, 0f, false, true, -6.65f, -10f)
                arcToRelative(90f, 90f, 0f, true, false, -99.52f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, -6.65f, 10f)
                arcTo(102f, 102f, 0f, true, true, 230f, 128f)
                close()
            }
        }.build()
        return _ApplePodcastsLogo!!
    }

@Suppress("ObjectPropertyName")
private var _ApplePodcastsLogo: ImageVector? = null
