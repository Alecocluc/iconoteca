package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.PowerSettingsNew: ImageVector
    get() {
        if (_PowerSettingsNew != null) {
            return _PowerSettingsNew!!
        }
        _PowerSettingsNew = ImageVector.Builder(
            name = "PowerSettingsNew",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(2f)
                verticalLineTo(3f)
                close()
                moveToRelative(4.83f, 2.17f)
                lineToRelative(-1.42f, 1.42f)
                arcTo(6.92f, 6.92f, 0f, false, true, 19f, 12f)
                curveToRelative(0f, 3.87f, -3.13f, 7f, -7f, 7f)
                arcTo(6.995f, 6.995f, 0f, false, true, 7.58f, 6.58f)
                lineTo(6.17f, 5.17f)
                arcTo(8.932f, 8.932f, 0f, false, false, 3f, 12f)
                arcToRelative(9f, 9f, 0f, false, false, 18f, 0f)
                curveToRelative(0f, -2.74f, -1.23f, -5.18f, -3.17f, -6.83f)
                close()
            }
        }.build()
        return _PowerSettingsNew!!
    }

@Suppress("ObjectPropertyName")
private var _PowerSettingsNew: ImageVector? = null
