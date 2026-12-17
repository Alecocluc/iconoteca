package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.IosArrow24: ImageVector
    get() {
        if (_IosArrow24 != null) {
            return _IosArrow24!!
        }
        _IosArrow24 = ImageVector.Builder(
            name = "IosArrow24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(4.3f, 12f)
                lineToRelative(8.49f, -8.73f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.08f, -1.04f)
                lineToRelative(-9f, 9.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.04f)
                lineToRelative(9f, 9.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.08f, -1.04f)
                lineTo(4.29f, 12f)
                close()
            }
        }.build()
        return _IosArrow24!!
    }

@Suppress("ObjectPropertyName")
private var _IosArrow24: ImageVector? = null
