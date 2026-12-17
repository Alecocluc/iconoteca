package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.QuestionCircle28: ImageVector
    get() {
        if (_QuestionCircle28 != null) {
            return _QuestionCircle28!!
        }
        _QuestionCircle28 = ImageVector.Builder(
            name = "QuestionCircle28",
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
                moveToRelative(0f, 16.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
                moveToRelative(0f, -11.75f)
                arcToRelative(3.85f, 3.85f, 0f, false, false, -3.75f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                curveToRelative(0f, -1.18f, 1.1f, -2.25f, 2.25f, -2.25f)
                arcToRelative(2.36f, 2.36f, 0f, false, true, 2.25f, 2.25f)
                curveToRelative(0f, 0.88f, -0.24f, 1.38f, -0.93f, 2.08f)
                lineToRelative(-0.16f, 0.15f)
                lineToRelative(-0.57f, 0.52f)
                curveToRelative(-0.94f, 0.9f, -1.34f, 1.6f, -1.34f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                curveToRelative(0f, -0.65f, 0.21f, -1.03f, 0.89f, -1.67f)
                lineToRelative(0.16f, -0.15f)
                lineToRelative(0.2f, -0.19f)
                lineToRelative(0.2f, -0.18f)
                curveToRelative(1.08f, -1.04f, 1.55f, -1.88f, 1.55f, -3.31f)
                arcTo(3.85f, 3.85f, 0f, false, false, 14f, 6.75f)
                close()
            }
        }.build()
        return _QuestionCircle28!!
    }

@Suppress("ObjectPropertyName")
private var _QuestionCircle28: ImageVector? = null
