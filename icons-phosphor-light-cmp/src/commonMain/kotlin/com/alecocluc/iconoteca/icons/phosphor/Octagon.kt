package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Octagon: ImageVector
    get() {
        if (_Octagon != null) {
            return _Octagon!!
        }
        _Octagon = ImageVector.Builder(
            name = "Octagon",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(225.9f, 81.65f)
                lineTo(174.35f, 30.1f)
                arcToRelative(13.92f, 13.92f, 0f, false, false, -9.9f, -4.1f)
                horizontalLineTo(91.55f)
                arcToRelative(13.92f, 13.92f, 0f, false, false, -9.9f, 4.1f)
                lineTo(30.1f, 81.65f)
                arcToRelative(13.92f, 13.92f, 0f, false, false, -4.1f, 9.9f)
                verticalLineToRelative(72.9f)
                arcToRelative(13.92f, 13.92f, 0f, false, false, 4.1f, 9.9f)
                lineTo(81.65f, 225.9f)
                arcToRelative(13.92f, 13.92f, 0f, false, false, 9.9f, 4.1f)
                horizontalLineToRelative(72.9f)
                arcToRelative(13.92f, 13.92f, 0f, false, false, 9.9f, -4.1f)
                lineToRelative(51.55f, -51.55f)
                arcToRelative(13.92f, 13.92f, 0f, false, false, 4.1f, -9.9f)
                verticalLineTo(91.55f)
                arcTo(13.92f, 13.92f, 0f, false, false, 225.9f, 81.65f)
                close()
                moveToRelative(-7.9f, 82.8f)
                arcToRelative(2f, 2f, 0f, false, true, -0.59f, 1.42f)
                lineToRelative(-51.55f, 51.54f)
                arcToRelative(2f, 2f, 0f, false, true, -1.41f, 0.59f)
                horizontalLineTo(91.55f)
                arcToRelative(2f, 2f, 0f, false, true, -1.42f, -0.59f)
                lineTo(38.59f, 165.87f)
                arcToRelative(2f, 2f, 0f, false, true, -0.59f, -1.42f)
                verticalLineTo(91.55f)
                arcToRelative(2f, 2f, 0f, false, true, 0.59f, -1.42f)
                lineTo(90.14f, 38.59f)
                arcTo(2f, 2f, 0f, false, true, 91.55f, 38f)
                horizontalLineToRelative(72.9f)
                arcToRelative(2f, 2f, 0f, false, true, 1.42f, 0.59f)
                lineToRelative(51.54f, 51.55f)
                arcToRelative(2f, 2f, 0f, false, true, 0.59f, 1.41f)
                close()
            }
        }.build()
        return _Octagon!!
    }

@Suppress("ObjectPropertyName")
private var _Octagon: ImageVector? = null
