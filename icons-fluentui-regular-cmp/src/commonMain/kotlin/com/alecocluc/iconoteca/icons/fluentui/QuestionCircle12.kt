package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.QuestionCircle12: ImageVector
    get() {
        if (_QuestionCircle12 != null) {
            return _QuestionCircle12!!
        }
        _QuestionCircle12 = ImageVector.Builder(
            name = "QuestionCircle12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.27f, 4.21f)
                arcToRelative(0.63f, 0.63f, 0f, false, false, -0.27f, 0.54f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                curveToRelative(0f, -0.59f, 0.27f, -1.04f, 0.67f, -1.34f)
                curveTo(5.05f, 3.12f, 5.54f, 3f, 6f, 3f)
                curveToRelative(0.46f, 0f, 0.95f, 0.12f, 1.33f, 0.4f)
                curveToRelative(0.4f, 0.3f, 0.67f, 0.76f, 0.67f, 1.35f)
                curveToRelative(0f, 0.43f, -0.14f, 0.76f, -0.37f, 1f)
                curveToRelative(-0.18f, 0.2f, -0.41f, 0.34f, -0.58f, 0.43f)
                lineTo(7f, 6.21f)
                curveToRelative(-0.19f, 0.11f, -0.3f, 0.19f, -0.37f, 0.28f)
                curveToRelative(-0.06f, 0.09f, -0.13f, 0.22f, -0.13f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                curveToRelative(0f, -0.46f, 0.12f, -0.82f, 0.34f, -1.1f)
                curveToRelative(0.2f, -0.27f, 0.47f, -0.43f, 0.66f, -0.54f)
                lineToRelative(0.03f, -0.02f)
                curveToRelative(0.2f, -0.11f, 0.3f, -0.17f, 0.37f, -0.25f)
                curveToRelative(0.05f, -0.05f, 0.1f, -0.13f, 0.1f, -0.33f)
                curveToRelative(0f, -0.25f, -0.1f, -0.42f, -0.27f, -0.54f)
                arcTo(1.25f, 1.25f, 0f, false, false, 6f, 4f)
                curveToRelative(-0.29f, 0f, -0.55f, 0.08f, -0.73f, 0.21f)
                close()
                moveTo(6f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveTo(1f, 6f)
                arcToRelative(5f, 5f, 0f, true, true, 10f, 0f)
                arcTo(5f, 5f, 0f, false, true, 1f, 6f)
                close()
                moveToRelative(5f, -4f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
        }.build()
        return _QuestionCircle12!!
    }

@Suppress("ObjectPropertyName")
private var _QuestionCircle12: ImageVector? = null
