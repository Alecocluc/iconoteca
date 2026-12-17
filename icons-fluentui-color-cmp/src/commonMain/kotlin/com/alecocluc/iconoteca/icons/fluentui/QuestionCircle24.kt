package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.QuestionCircle24: ImageVector
    get() {
        if (_QuestionCircle24 != null) {
            return _QuestionCircle24!!
        }
        _QuestionCircle24 = ImageVector.Builder(
            name = "QuestionCircle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF2764E7), start = Offset(2f, 2f), end = Offset(22f, 22f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, true, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -20f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFCCEAFF), start = Offset(9.73f, 6.94f), end = Offset(13.01f, 17.74f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 15.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(0f, -8.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 9.25f, 9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0.1f)
                verticalLineToRelative(-0.1f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                curveToRelative(0f, 0.54f, -0.13f, 0.8f, -0.64f, 1.33f)
                lineToRelative(-0.14f, 0.14f)
                curveToRelative(-0.88f, 0.88f, -1.22f, 1.45f, -1.22f, 2.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                curveToRelative(0f, -0.54f, 0.13f, -0.8f, 0.64f, -1.33f)
                lineToRelative(0.14f, -0.14f)
                curveToRelative(0.88f, -0.88f, 1.22f, -1.45f, 1.22f, -2.53f)
                arcTo(2.75f, 2.75f, 0f, false, false, 12f, 6.75f)
                close()
            }
        }.build()
        return _QuestionCircle24!!
    }

@Suppress("ObjectPropertyName")
private var _QuestionCircle24: ImageVector? = null
