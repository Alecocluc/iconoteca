package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Diamond24: ImageVector
    get() {
        if (_Diamond24 != null) {
            return _Diamond24!!
        }
        _Diamond24 = ImageVector.Builder(
            name = "Diamond24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.71f, 1.96f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 4.6f, 0f)
                lineToRelative(7.75f, 7.75f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, 4.6f)
                lineToRelative(-7.75f, 7.75f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -4.6f, 0f)
                lineTo(1.96f, 14.3f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, -4.6f)
                lineToRelative(7.75f, -7.75f)
                close()
                moveToRelative(3.54f, 1.06f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.48f, 0f)
                lineToRelative(-7.75f, 7.75f)
                curveToRelative(-0.68f, 0.69f, -0.68f, 1.8f, 0f, 2.48f)
                lineTo(10.77f, 21f)
                curveToRelative(0.69f, 0.68f, 1.8f, 0.68f, 2.48f, 0f)
                lineTo(21f, 13.25f)
                curveToRelative(0.68f, -0.69f, 0.68f, -1.8f, 0f, -2.48f)
                lineToRelative(-7.75f, -7.75f)
                close()
            }
        }.build()
        return _Diamond24!!
    }

@Suppress("ObjectPropertyName")
private var _Diamond24: ImageVector? = null
