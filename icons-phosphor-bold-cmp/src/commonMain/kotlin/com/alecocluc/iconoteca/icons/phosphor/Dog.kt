package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Dog: ImageVector
    get() {
        if (_Dog != null) {
            return _Dog!!
        }
        _Dog = ImageVector.Builder(
            name = "Dog",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(108f, 136f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 108f, 136f)
                close()
                moveToRelative(56f, -16f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 164f, 120f)
                close()
                moveToRelative(68.24f, 26.18f)
                arcToRelative(20.42f, 20.42f, 0f, false, true, -8.41f, 1.85f)
                arcToRelative(19.59f, 19.59f, 0f, false, true, -3.83f, -0.39f)
                verticalLineTo(184f)
                arcToRelative(44.05f, 44.05f, 0f, false, true, -44f, 44f)
                horizontalLineTo(80f)
                arcToRelative(44.05f, 44.05f, 0f, false, true, -44f, -44f)
                verticalLineTo(147.63f)
                arcToRelative(19f, 19f, 0f, false, true, -3.85f, 0.39f)
                arcToRelative(20.31f, 20.31f, 0f, false, true, -8.39f, -1.84f)
                arcToRelative(19.71f, 19.71f, 0f, false, true, -11.4f, -21.9f)
                lineToRelative(16.42f, -88f)
                arcTo(20f, 20f, 0f, false, true, 53.29f, 20.59f)
                lineToRelative(0.47f, 0.13f)
                lineToRelative(52f, 15.27f)
                horizontalLineToRelative(44.54f)
                lineToRelative(52f, -15.27f)
                lineToRelative(0.47f, -0.13f)
                arcToRelative(20f, 20f, 0f, false, true, 24.51f, 15.72f)
                lineToRelative(16.42f, 88f)
                arcTo(19.71f, 19.71f, 0f, false, true, 232.24f, 146.18f)
                close()
                moveToRelative(-60f, -91.63f)
                lineTo(217f, 112.42f)
                lineTo(204.44f, 45.09f)
                close()
                moveTo(39f, 112.42f)
                lineTo(83.76f, 54.55f)
                lineToRelative(-32.2f, -9.46f)
                close()
                moveTo(196f, 184f)
                verticalLineTo(124.48f)
                lineTo(146.11f, 60f)
                horizontalLineTo(109.89f)
                lineTo(60f, 124.48f)
                verticalLineTo(184f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(-7f)
                lineToRelative(-12.48f, -12.49f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(128f, 175f)
                lineToRelative(7.51f, -7.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineTo(140f, 197f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(36f)
                arcTo(20f, 20f, 0f, false, false, 196f, 184f)
                close()
            }
        }.build()
        return _Dog!!
    }

@Suppress("ObjectPropertyName")
private var _Dog: ImageVector? = null
