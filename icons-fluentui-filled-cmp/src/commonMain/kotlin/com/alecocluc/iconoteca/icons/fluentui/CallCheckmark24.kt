package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallCheckmark24: ImageVector
    get() {
        if (_CallCheckmark24 != null) {
            return _CallCheckmark24!!
        }
        _CallCheckmark24 = ImageVector.Builder(
            name = "CallCheckmark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.78f, 3.28f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineTo(15f, 7.94f)
                lineToRelative(-1.87f, -1.87f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(2.4f, 2.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 0f)
                lineToRelative(6.25f, -6.25f)
                close()
                moveTo(6.85f, 2.1f)
                lineToRelative(-1.08f, 0.34f)
                arcToRelative(3.26f, 3.26f, 0f, false, false, -2.15f, 2.4f)
                curveToRelative(-0.62f, 2.73f, 0.13f, 6.05f, 2.26f, 9.97f)
                curveToRelative(2.13f, 3.91f, 4.47f, 6.26f, 7f, 7.05f)
                curveToRelative(1.08f, 0.34f, 2.24f, 0.04f, 3.06f, -0.77f)
                lineToRelative(0.81f, -0.82f)
                curveToRelative(0.77f, -0.77f, 0.88f, -2.02f, 0.26f, -2.92f)
                lineToRelative(-1.23f, -1.81f)
                arcToRelative(2.03f, 2.03f, 0f, false, false, -2.33f, -0.82f)
                lineToRelative(-2.28f, 0.76f)
                arcToRelative(8.68f, 8.68f, 0f, false, true, -2.27f, -2.6f)
                arcToRelative(8.01f, 8.01f, 0f, false, true, -1.08f, -3.17f)
                lineToRelative(1.9f, -1.8f)
                curveToRelative(0.67f, -0.65f, 0.88f, -1.69f, 0.5f, -2.57f)
                lineToRelative(-0.85f, -2.03f)
                arcTo(2.06f, 2.06f, 0f, false, false, 6.85f, 2.1f)
                close()
            }
        }.build()
        return _CallCheckmark24!!
    }

@Suppress("ObjectPropertyName")
private var _CallCheckmark24: ImageVector? = null
