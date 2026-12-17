package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallChevronDown24: ImageVector
    get() {
        if (_CallChevronDown24 != null) {
            return _CallChevronDown24!!
        }
        _CallChevronDown24 = ImageVector.Builder(
            name = "CallChevronDown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.85f, 2.1f)
                curveToRelative(1f, -0.33f, 2.09f, 0.2f, 2.52f, 1.21f)
                lineToRelative(0.86f, 2.03f)
                curveToRelative(0.37f, 0.88f, 0.16f, 1.92f, -0.52f, 2.57f)
                lineTo(7.82f, 9.7f)
                arcToRelative(8.68f, 8.68f, 0f, false, false, 3.36f, 5.77f)
                lineToRelative(2.27f, -0.76f)
                curveToRelative(0.86f, -0.29f, 1.8f, 0.04f, 2.33f, 0.82f)
                lineToRelative(1.23f, 1.81f)
                curveToRelative(0.62f, 0.9f, 0.5f, 2.15f, -0.26f, 2.92f)
                lineToRelative(-0.81f, 0.82f)
                arcToRelative(3.02f, 3.02f, 0f, false, true, -3.05f, 0.77f)
                curveToRelative(-2.54f, -0.79f, -4.88f, -3.14f, -7f, -7.05f)
                curveToRelative(-2.14f, -3.92f, -2.9f, -7.24f, -2.27f, -9.97f)
                arcToRelative(3.26f, 3.26f, 0f, false, true, 2.15f, -2.4f)
                lineToRelative(1.08f, -0.35f)
                close()
                moveToRelative(13.87f, 2.62f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                lineToRelative(-4f, 4f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-4f, -4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(3.47f, 3.47f)
                lineToRelative(3.47f, -3.47f)
                close()
            }
        }.build()
        return _CallChevronDown24!!
    }

@Suppress("ObjectPropertyName")
private var _CallChevronDown24: ImageVector? = null
