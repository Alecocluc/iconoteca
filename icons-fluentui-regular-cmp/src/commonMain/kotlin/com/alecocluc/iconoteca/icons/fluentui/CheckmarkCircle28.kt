package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CheckmarkCircle28: ImageVector
    get() {
        if (_CheckmarkCircle28 != null) {
            return _CheckmarkCircle28!!
        }
        _CheckmarkCircle28 = ImageVector.Builder(
            name = "CheckmarkCircle28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, true, true, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(10.5f, 10.5f, 0f, true, false, 0f, 21f)
                arcToRelative(10.5f, 10.5f, 0f, false, false, 0f, -21f)
                close()
                moveToRelative(4.47f, 6.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                lineToRelative(-6.5f, 6.5f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(2.97f, 2.97f)
                lineToRelative(5.97f, -5.97f)
                close()
            }
        }.build()
        return _CheckmarkCircle28!!
    }

@Suppress("ObjectPropertyName")
private var _CheckmarkCircle28: ImageVector? = null
