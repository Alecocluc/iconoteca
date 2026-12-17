package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FlagCheckered: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 48f)
                verticalLineToRelative(64f)
                curveToRelative(-19.89f, 17.23f, -38.23f, 18.39f, -56f, 13.48f)
                verticalLineToRelative(-64f)
                curveTo(177.76f, 66.39f, 196.11f, 65.23f, 216f, 48f)
                close()
                moveTo(96f, 98.52f)
                verticalLineToRelative(-64f)
                curveTo(78.24f, 29.61f, 59.89f, 30.77f, 40f, 48f)
                verticalLineToRelative(64f)
                curveTo(59.89f, 94.78f, 78.23f, 93.61f, 96f, 98.52f)
                verticalLineToRelative(56f)
                curveToRelative(21.62f, 6f, 42.38f, 21f, 64f, 27f)
                verticalLineToRelative(-56f)
                curveToRelative(-21.62f, -6f, -42.38f, -21f, -64f, -27f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(219.32f, 40.75f)
                arcTo(8f, 8f, 0f, false, false, 210.76f, 42f)
                curveToRelative(-28f, 24.22f, -51.72f, 12.48f, -79.21f, -1.13f)
                curveTo(103.07f, 26.76f, 70.78f, 10.79f, 34.76f, 42f)
                arcTo(8f, 8f, 0f, false, false, 32f, 48f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(171.77f)
                curveToRelative(26.79f, -21.16f, 49.87f, -9.75f, 76.45f, 3.41f)
                curveToRelative(28.49f, 14.09f, 60.77f, 30.06f, 96.79f, -1.13f)
                arcToRelative(8f, 8f, 0f, false, false, 2.76f, -6f)
                verticalLineTo(48f)
                arcTo(8f, 8f, 0f, false, false, 219.32f, 40.75f)
                close()
                moveTo(88f, 144.7f)
                arcToRelative(65.5f, 65.5f, 0f, false, false, -9.42f, -0.71f)
                arcTo(60.06f, 60.06f, 0f, false, false, 48f, 152.43f)
                verticalLineTo(115.78f)
                curveToRelative(14f, -11.06f, 27f, -13.22f, 40f, -10.88f)
                close()
                moveToRelative(0f, -56f)
                arcToRelative(60.06f, 60.06f, 0f, false, false, -40f, 7.75f)
                verticalLineTo(51.78f)
                curveTo(62f, 40.72f, 75f, 38.57f, 88f, 40.91f)
                close()
                moveToRelative(64f, 81.63f)
                curveToRelative(-6.66f, -2.67f, -13.43f, -6f, -20.45f, -9.48f)
                curveToRelative(-8.82f, -4.37f, -18f, -8.9f, -27.55f, -12.17f)
                verticalLineToRelative(-39f)
                curveToRelative(6.66f, 2.66f, 13.43f, 6f, 20.45f, 9.48f)
                curveToRelative(8.82f, 4.37f, 18f, 8.9f, 27.55f, 12.17f)
                close()
                moveToRelative(0f, -56f)
                curveToRelative(-6.66f, -2.67f, -13.43f, -6f, -20.45f, -9.49f)
                curveToRelative(-8.82f, -4.36f, -18f, -8.9f, -27.55f, -12.17f)
                verticalLineToRelative(-47f)
                curveToRelative(6.66f, 2.66f, 13.43f, 6f, 20.45f, 9.48f)
                curveToRelative(8.82f, 4.36f, 18f, 8.9f, 27.55f, 12.17f)
                close()
                moveToRelative(56f, 49.92f)
                curveToRelative(-14f, 11.06f, -27f, 13.21f, -40f, 10.87f)
                verticalLineToRelative(-39.8f)
                arcToRelative(65.5f, 65.5f, 0f, false, false, 9.42f, 0.72f)
                arcTo(60.11f, 60.11f, 0f, false, false, 208f, 127.57f)
                close()
                moveToRelative(0f, -56f)
                curveToRelative(-14f, 11.06f, -27f, 13.22f, -40f, 10.88f)
                verticalLineTo(71.34f)
                arcToRelative(60.05f, 60.05f, 0f, false, false, 40f, -7.74f)
                close()
            }
        }.build()
        return _FlagCheckered!!
    }

@Suppress("ObjectPropertyName")
private var _FlagCheckered: ImageVector? = null
