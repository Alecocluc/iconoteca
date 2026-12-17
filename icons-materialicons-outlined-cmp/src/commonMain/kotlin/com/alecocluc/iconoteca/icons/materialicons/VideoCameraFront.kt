package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.VideoCameraFront: ImageVector
    get() {
        if (_VideoCameraFront != null) {
            return _VideoCameraFront!!
        }
        _VideoCameraFront = ImageVector.Builder(
            name = "VideoCameraFront",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 10.48f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-4.48f)
                lineToRelative(4f, 3.98f)
                verticalLineToRelative(-11f)
                lineToRelative(-4f, 3.98f)
                close()
                moveToRelative(-2f, -0.79f)
                verticalLineTo(18f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(3.69f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 10f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 15.43f)
                curveToRelative(0f, -0.81f, -0.48f, -1.53f, -1.22f, -1.85f)
                arcToRelative(6.95f, 6.95f, 0f, false, false, -5.56f, 0f)
                arcTo(2.01f, 2.01f, 0f, false, false, 6f, 15.43f)
                verticalLineTo(16f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-0.57f)
                close()
            }
        }.build()
        return _VideoCameraFront!!
    }

@Suppress("ObjectPropertyName")
private var _VideoCameraFront: ImageVector? = null
