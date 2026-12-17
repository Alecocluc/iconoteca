package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.AirTrafficControl: ImageVector
    get() {
        if (_AirTrafficControl != null) {
            return _AirTrafficControl!!
        }
        _AirTrafficControl = ImageVector.Builder(
            name = "AirTrafficControl",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(227.47f, 64f)
                arcTo(14f, 14f, 0f, false, false, 216f, 58f)
                horizontalLineTo(134f)
                verticalLineTo(22f)
                horizontalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(18f)
                verticalLineTo(58f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26.84f, 76.78f)
                lineToRelative(26.19f, 72f)
                arcTo(14f, 14f, 0f, false, false, 66.18f, 158f)
                horizontalLineTo(98f)
                verticalLineToRelative(66f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(158f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(66f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(158f)
                horizontalLineToRelative(31.82f)
                arcTo(14f, 14f, 0f, false, false, 203f, 148.78f)
                lineToRelative(26.19f, -72f)
                arcTo(14f, 14f, 0f, false, false, 227.47f, 64f)
                close()
                moveTo(109f, 146f)
                lineTo(95.19f, 70f)
                horizontalLineToRelative(65.62f)
                lineTo(147f, 146f)
                close()
                moveTo(64.3f, 144.68f)
                lineToRelative(-26.18f, -72f)
                arcToRelative(2f, 2f, 0f, false, true, 0.24f, -1.83f)
                arcTo(1.94f, 1.94f, 0f, false, true, 40f, 70f)
                horizontalLineTo(83f)
                lineToRelative(13.82f, 76f)
                horizontalLineTo(66.18f)
                arcTo(2f, 2f, 0f, false, true, 64.3f, 144.68f)
                close()
                moveToRelative(153.58f, -72f)
                lineToRelative(-26.18f, 72f)
                arcToRelative(2f, 2f, 0f, false, true, -1.88f, 1.32f)
                horizontalLineTo(159.19f)
                lineTo(173f, 70f)
                horizontalLineToRelative(43f)
                arcToRelative(1.94f, 1.94f, 0f, false, true, 1.64f, 0.85f)
                arcTo(2f, 2f, 0f, false, true, 217.88f, 72.68f)
                close()
            }
        }.build()
        return _AirTrafficControl!!
    }

@Suppress("ObjectPropertyName")
private var _AirTrafficControl: ImageVector? = null
