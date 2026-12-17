package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.FileUpload: ImageVector
    get() {
        if (_FileUpload != null) {
            return _FileUpload!!
        }
        _FileUpload = ImageVector.Builder(
            name = "FileUpload",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(9.83f, 8f)
                horizontalLineTo(11f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2f)
                verticalLineTo(8f)
                horizontalLineToRelative(1.17f)
                lineTo(12f, 5.83f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 18f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(2f)
                horizontalLineTo(5f)
                close()
                moveToRelative(0f, -8f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(4f)
                lineToRelative(-7f, -7f)
                lineToRelative(-7f, 7f)
                close()
                moveToRelative(8f, -2f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-2f)
                verticalLineTo(8f)
                horizontalLineTo(9.83f)
                lineTo(12f, 5.83f)
                lineTo(14.17f, 8f)
                horizontalLineTo(13f)
                close()
            }
        }.build()
        return _FileUpload!!
    }

@Suppress("ObjectPropertyName")
private var _FileUpload: ImageVector? = null
