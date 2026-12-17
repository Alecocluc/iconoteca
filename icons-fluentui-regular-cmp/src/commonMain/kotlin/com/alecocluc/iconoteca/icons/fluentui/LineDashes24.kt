package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LineDashes24: ImageVector
    get() {
        if (_LineDashes24 != null) {
            return _LineDashes24!!
        }
        _LineDashes24 = ImageVector.Builder(
            name = "LineDashes24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.79f, 2.22f)
                curveToRelative(0.29f, 0.3f, 0.29f, 0.77f, 0f, 1.06f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.07f, -1.06f)
                lineToRelative(1f, -1f)
                curveToRelative(0.3f, -0.29f, 0.77f, -0.29f, 1.07f, 0f)
                close()
                moveToRelative(-4.01f, 4f)
                curveToRelative(0.29f, 0.3f, 0.29f, 0.77f, 0f, 1.06f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(1.5f, -1.5f)
                curveToRelative(0.29f, -0.29f, 0.76f, -0.29f, 1.06f, 0f)
                close()
                moveToRelative(-4.5f, 4.5f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(1.5f, -1.5f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
                moveToRelative(-4.5f, 5.56f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineToRelative(1.5f, -1.5f)
                close()
                moveToRelative(-4.5f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(1f, -1f)
                close()
            }
        }.build()
        return _LineDashes24!!
    }

@Suppress("ObjectPropertyName")
private var _LineDashes24: ImageVector? = null
