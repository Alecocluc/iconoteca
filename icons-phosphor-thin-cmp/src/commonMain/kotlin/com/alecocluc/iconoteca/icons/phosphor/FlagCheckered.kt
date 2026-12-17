package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FlagCheckered: ImageVector
    get() {
        if (_FlagCheckered != null) {
            return _FlagCheckered!!
        }
        _FlagCheckered = ImageVector.Builder(
            name = "FlagCheckered",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(217.66f, 44.44f)
                arcToRelative(4f, 4f, 0f, false, false, -4.28f, 0.61f)
                curveToRelative(-30f, 26f, -56f, 13.08f, -83.61f, -0.56f)
                curveToRelative(-28.7f, -14.2f, -58.38f, -28.88f, -92.39f, 0.56f)
                arcToRelative(4f, 4f, 0f, false, false, -1.38f, 3f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(169.87f)
                curveToRelative(29.41f, -24.39f, 55.08f, -11.69f, 82.23f, 1.74f)
                curveToRelative(28.7f, 14.19f, 58.38f, 28.88f, 92.39f, -0.56f)
                arcToRelative(4f, 4f, 0f, false, false, 1.38f, -3f)
                verticalLineToRelative(-120f)
                arcTo(4f, 4f, 0f, false, false, 217.66f, 44.44f)
                close()
                moveTo(212f, 56.32f)
                verticalLineTo(110.2f)
                curveToRelative(-16.91f, 14f, -32.58f, 15.78f, -48f, 12.2f)
                verticalLineTo(66.67f)
                curveTo(179.24f, 69.9f, 195.09f, 68.37f, 212f, 56.32f)
                close()
                moveToRelative(-56f, 8.23f)
                verticalLineToRelative(55.54f)
                curveToRelative(-8.7f, -3f, -17.39f, -7.25f, -26.23f, -11.63f)
                curveToRelative(-9.76f, -4.83f, -19.64f, -9.71f, -29.77f, -12.9f)
                verticalLineTo(40f)
                curveToRelative(8.7f, 3f, 17.39f, 7.25f, 26.23f, 11.62f)
                curveTo(136f, 56.49f, 145.87f, 61.37f, 156f, 64.55f)
                close()
                moveTo(92f, 37.73f)
                verticalLineTo(93.44f)
                curveToRelative(-15.24f, -3.23f, -31.09f, -1.69f, -48f, 10.37f)
                verticalLineTo(49.93f)
                curveTo(60.91f, 35.9f, 76.58f, 34.15f, 92f, 37.73f)
                close()
                moveTo(44f, 159.78f)
                verticalLineTo(113.9f)
                curveToRelative(16.91f, -14f, 32.58f, -15.79f, 48f, -12.21f)
                verticalLineToRelative(47.73f)
                arcTo(64.48f, 64.48f, 0f, false, false, 78.64f, 148f)
                curveTo(67.52f, 148f, 56f, 151.2f, 44f, 159.78f)
                close()
                moveToRelative(56f, -8.23f)
                verticalLineTo(104f)
                curveToRelative(8.71f, 3f, 17.39f, 7.26f, 26.23f, 11.63f)
                curveToRelative(9.76f, 4.83f, 19.64f, 9.7f, 29.77f, 12.89f)
                verticalLineToRelative(47.54f)
                curveToRelative(-8.71f, -3f, -17.39f, -7.25f, -26.23f, -11.62f)
                curveTo(120f, 159.61f, 110.13f, 154.73f, 100f, 151.55f)
                close()
                moveToRelative(64f, 26.82f)
                verticalLineTo(130.65f)
                arcToRelative(64.48f, 64.48f, 0f, false, false, 13.36f, 1.47f)
                curveToRelative(11.12f, 0f, 22.61f, -3.27f, 34.64f, -11.85f)
                verticalLineToRelative(45.9f)
                curveTo(195.09f, 180.19f, 179.42f, 182f, 164f, 178.37f)
                close()
            }
        }.build()
        return _FlagCheckered!!
    }

@Suppress("ObjectPropertyName")
private var _FlagCheckered: ImageVector? = null
