package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Tag: ImageVector
    get() {
        if (_Tag != null) {
            return _Tag!!
        }
        _Tag = ImageVector.Builder(
            name = "Tag",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(243.31f, 136f)
                lineTo(144f, 36.69f)
                arcTo(15.86f, 15.86f, 0f, false, false, 132.69f, 32f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(92.69f)
                arcTo(15.86f, 15.86f, 0f, false, false, 36.69f, 144f)
                lineTo(136f, 243.31f)
                arcToRelative(16f, 16f, 0f, false, false, 22.63f, 0f)
                lineToRelative(84.68f, -84.68f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, -22.63f)
                close()
                moveToRelative(-96f, 96f)
                lineTo(48f, 132.69f)
                verticalLineTo(48f)
                horizontalLineToRelative(84.69f)
                lineTo(232f, 147.31f)
                close()
                moveTo(96f, 84f)
                arcTo(12f, 12f, 0f, true, true, 84f, 72f)
                arcTo(12f, 12f, 0f, false, true, 96f, 84f)
                close()
            }
        }.build()
        return _Tag!!
    }

@Suppress("ObjectPropertyName")
private var _Tag: ImageVector? = null
