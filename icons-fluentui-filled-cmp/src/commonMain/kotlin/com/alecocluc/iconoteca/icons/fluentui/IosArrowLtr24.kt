package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.IosArrowLtr24: ImageVector
    get() {
        if (_IosArrowLtr24 != null) {
            return _IosArrowLtr24!!
        }
        _IosArrowLtr24 = ImageVector.Builder(
            name = "IosArrowLtr24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.73f, 3.69f)
                arcToRelative(1f, 1f, 0f, true, false, -1.46f, -1.38f)
                lineToRelative(-8.5f, 9f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.38f)
                lineToRelative(8.5f, 9f)
                arcToRelative(1f, 1f, 0f, true, false, 1.46f, -1.38f)
                lineTo(4.87f, 12f)
                lineToRelative(7.86f, -8.31f)
                close()
            }
        }.build()
        return _IosArrowLtr24!!
    }

@Suppress("ObjectPropertyName")
private var _IosArrowLtr24: ImageVector? = null
