package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.QuestionCircle32: ImageVector
    get() {
        if (_QuestionCircle32 != null) {
            return _QuestionCircle32!!
        }
        _QuestionCircle32 = ImageVector.Builder(
            name = "QuestionCircle32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF2764E7), start = Offset(2f, 2f), end = Offset(30f, 30f), tileMode = TileMode.Clamp),
            ) {
                moveTo(30f, 16f)
                arcToRelative(14f, 14f, 0f, true, true, -28f, 0f)
                arcToRelative(14f, 14f, 0f, false, true, 28f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFCCEAFF), start = Offset(12.71f, 8.27f), end = Offset(17.35f, 23.91f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17.5f, 22f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveTo(14f, 12f)
                curveToRelative(0f, -0.54f, 0.18f, -1.04f, 0.5f, -1.4f)
                curveToRelative(0.3f, -0.34f, 0.77f, -0.6f, 1.5f, -0.6f)
                curveToRelative(1.3f, 0f, 2.38f, 1.35f, 2.03f, 2.76f)
                curveToRelative(-0.18f, 0.72f, -0.61f, 1.13f, -1.26f, 1.75f)
                curveToRelative(-0.05f, 0.06f, -0.11f, 0.12f, -0.18f, 0.17f)
                curveToRelative(-0.72f, 0.7f, -1.59f, 1.65f, -1.59f, 3.32f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                curveToRelative(0f, -0.83f, 0.35f, -1.27f, 0.98f, -1.88f)
                lineToRelative(0.2f, -0.18f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 1.79f, -2.7f)
                arcTo(4.2f, 4.2f, 0f, false, false, 16f, 8f)
                arcToRelative(3.9f, 3.9f, 0f, false, false, -3f, 1.27f)
                arcTo(4.1f, 4.1f, 0f, false, false, 12f, 12f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                close()
            }
        }.build()
        return _QuestionCircle32!!
    }

@Suppress("ObjectPropertyName")
private var _QuestionCircle32: ImageVector? = null
