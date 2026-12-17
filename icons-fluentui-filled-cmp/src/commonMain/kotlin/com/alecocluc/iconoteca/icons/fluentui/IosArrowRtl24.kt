package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.IosArrowRtl24: ImageVector
    get() {
        if (_IosArrowRtl24 != null) {
            return _IosArrowRtl24!!
        }
        _IosArrowRtl24 = ImageVector.Builder(
            name = "IosArrowRtl24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.27f, 3.69f)
                arcToRelative(1f, 1f, 0f, true, true, 1.46f, -1.38f)
                lineToRelative(8.5f, 9f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.38f)
                lineToRelative(-8.5f, 9f)
                arcToRelative(1f, 1f, 0f, true, true, -1.46f, -1.38f)
                lineTo(19.12f, 12f)
                lineToRelative(-7.85f, -8.31f)
                close()
            }
        }.build()
        return _IosArrowRtl24!!
    }

@Suppress("ObjectPropertyName")
private var _IosArrowRtl24: ImageVector? = null
