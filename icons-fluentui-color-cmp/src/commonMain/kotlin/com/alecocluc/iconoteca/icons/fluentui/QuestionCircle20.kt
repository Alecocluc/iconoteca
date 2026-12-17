package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.QuestionCircle20: ImageVector
    get() {
        if (_QuestionCircle20 != null) {
            return _QuestionCircle20!!
        }
        _QuestionCircle20 = ImageVector.Builder(
            name = "QuestionCircle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF2764E7), start = Offset(2f, 2f), end = Offset(18f, 18f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, true, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFCCEAFF), start = Offset(7.94f, 5.67f), end = Offset(10.77f, 15.26f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 13.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(0f, -8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 2.63f, 0.98f)
                lineToRelative(-0.1f, 0.11f)
                lineToRelative(-0.12f, 0.1f)
                lineToRelative(-0.25f, 0.19f)
                arcTo(3.2f, 3.2f, 0f, false, false, 9.5f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                curveToRelative(0f, -0.76f, 0.2f, -1.25f, 0.53f, -1.61f)
                lineToRelative(0.08f, -0.08f)
                lineToRelative(0.08f, -0.07f)
                lineToRelative(0.09f, -0.07f)
                lineToRelative(0.22f, -0.17f)
                lineToRelative(0.15f, -0.12f)
                arcTo(2.5f, 2.5f, 0f, false, false, 10f, 5.5f)
                close()
            }
        }.build()
        return _QuestionCircle20!!
    }

@Suppress("ObjectPropertyName")
private var _QuestionCircle20: ImageVector? = null
