package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SubdirectoryArrowRight: ImageVector
    get() {
        if (_SubdirectoryArrowRight != null) {
            return _SubdirectoryArrowRight!!
        }
        _SubdirectoryArrowRight = ImageVector.Builder(
            name = "SubdirectoryArrowRight",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19f, 15f)
                lineToRelative(-6f, 6f)
                lineToRelative(-1.42f, -1.42f)
                lineTo(15.17f, 16f)
                horizontalLineTo(4f)
                verticalLineTo(4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(9.17f)
                lineToRelative(-3.59f, -3.58f)
                lineTo(13f, 9f)
                lineToRelative(6f, 6f)
                close()
            }
        }.build()
        return _SubdirectoryArrowRight!!
    }

@Suppress("ObjectPropertyName")
private var _SubdirectoryArrowRight: ImageVector? = null
