package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SubdirectoryArrowLeft: ImageVector
    get() {
        if (_SubdirectoryArrowLeft != null) {
            return _SubdirectoryArrowLeft!!
        }
        _SubdirectoryArrowLeft = ImageVector.Builder(
            name = "SubdirectoryArrowLeft",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11f, 9f)
                lineToRelative(1.42f, 1.42f)
                lineTo(8.83f, 14f)
                horizontalLineTo(18f)
                verticalLineTo(4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(12f)
                horizontalLineTo(8.83f)
                lineToRelative(3.59f, 3.58f)
                lineTo(11f, 21f)
                lineToRelative(-6f, -6f)
                lineToRelative(6f, -6f)
                close()
            }
        }.build()
        return _SubdirectoryArrowLeft!!
    }

@Suppress("ObjectPropertyName")
private var _SubdirectoryArrowLeft: ImageVector? = null
