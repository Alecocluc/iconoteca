package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.QuestionCircle16: ImageVector
    get() {
        if (_QuestionCircle16 != null) {
            return _QuestionCircle16!!
        }
        _QuestionCircle16 = ImageVector.Builder(
            name = "QuestionCircle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF2764E7), start = Offset(2f, 2f), end = Offset(14f, 14f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 8f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                arcTo(6f, 6f, 0f, false, true, 2f, 8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFCCEAFF), start = Offset(6.35f, 4.63f), end = Offset(8.56f, 12.22f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 10.5f)
                arcTo(0.75f, 0.75f, 0f, true, false, 8f, 12f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(0f, -6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                curveToRelative(0f, 0.37f, -0.08f, 0.58f, -0.37f, 0.9f)
                lineToRelative(-0.11f, 0.12f)
                lineToRelative(-0.27f, 0.27f)
                curveToRelative(-0.54f, 0.57f, -0.75f, 0.98f, -0.75f, 1.71f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                curveToRelative(0f, -0.37f, 0.08f, -0.58f, 0.37f, -0.9f)
                lineToRelative(0.11f, -0.12f)
                lineToRelative(0.27f, -0.27f)
                curveToRelative(0.54f, -0.57f, 0.75f, -0.98f, 0.75f, -1.71f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
            }
        }.build()
        return _QuestionCircle16!!
    }

@Suppress("ObjectPropertyName")
private var _QuestionCircle16: ImageVector? = null
