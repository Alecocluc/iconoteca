package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.FlagCheckered: ImageVector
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
                moveTo(219.32f, 40.75f)
                arcTo(8f, 8f, 0f, false, false, 210.76f, 42f)
                curveToRelative(-28f, 24.22f, -51.72f, 12.48f, -79.21f, -1.13f)
                curveTo(103.07f, 26.76f, 70.78f, 10.79f, 34.76f, 42f)
                horizontalLineToRelative(0f)
                arcTo(8f, 8f, 0f, false, false, 32f, 48f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(171.77f)
                curveToRelative(26.79f, -21.16f, 49.87f, -9.75f, 76.45f, 3.41f)
                curveToRelative(16.4f, 8.11f, 34.06f, 16.85f, 53f, 16.85f)
                curveToRelative(13.93f, 0f, 28.54f, -4.75f, 43.82f, -18f)
                arcToRelative(8f, 8f, 0f, false, false, 2.76f, -6f)
                verticalLineTo(48f)
                arcTo(8f, 8f, 0f, false, false, 219.32f, 40.75f)
                close()
                moveTo(48f, 152.44f)
                verticalLineTo(105.88f)
                curveTo(64.85f, 94.6f, 80.64f, 94.29f, 96f, 98.54f)
                verticalLineToRelative(47.74f)
                curveTo(80.87f, 142.47f, 64.87f, 142.71f, 48f, 152.44f)
                close()
                moveToRelative(160f, 11.81f)
                curveToRelative(-16.87f, 13.32f, -32.27f, 13.72f, -48f, 8.91f)
                verticalLineTo(125.49f)
                curveToRelative(-21.62f, -6f, -42.38f, -21f, -64f, -26.95f)
                horizontalLineToRelative(0f)
                verticalLineTo(42.87f)
                curveToRelative(9.25f, 2.83f, 18.61f, 7.45f, 28.45f, 12.32f)
                curveToRelative(11.26f, 5.57f, 23.11f, 11.43f, 35.55f, 14.56f)
                verticalLineToRelative(55.74f)
                curveToRelative(15.35f, 4.25f, 31.14f, 3.94f, 48f, -7.35f)
                close()
            }
        }.build()
        return _FlagCheckered!!
    }

@Suppress("ObjectPropertyName")
private var _FlagCheckered: ImageVector? = null
