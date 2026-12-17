package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.IosArrowRtl24: ImageVector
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
                moveToRelative(19.7f, 12f)
                lineToRelative(-8.49f, -8.73f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.08f, -1.04f)
                lineToRelative(9f, 9.25f)
                curveToRelative(0.28f, 0.29f, 0.28f, 0.75f, 0f, 1.04f)
                lineToRelative(-9f, 9.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.08f, -1.04f)
                lineToRelative(8.5f, -8.73f)
                close()
            }
        }.build()
        return _IosArrowRtl24!!
    }

@Suppress("ObjectPropertyName")
private var _IosArrowRtl24: ImageVector? = null
