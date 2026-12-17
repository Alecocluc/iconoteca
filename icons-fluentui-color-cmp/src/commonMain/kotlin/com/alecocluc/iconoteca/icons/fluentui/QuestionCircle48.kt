package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.QuestionCircle48: ImageVector
    get() {
        if (_QuestionCircle48 != null) {
            return _QuestionCircle48!!
        }
        _QuestionCircle48 = ImageVector.Builder(
            name = "QuestionCircle48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF212121)),
            ) {
                moveTo(24f, 4f)
                arcToRelative(20f, 20f, 0f, true, true, 0f, 40f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, -40f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF2764E7), start = Offset(4f, 4f), end = Offset(44f, 44f), tileMode = TileMode.Clamp),
            ) {
                moveTo(24f, 4f)
                arcToRelative(20f, 20f, 0f, true, true, 0f, 40f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, -40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFD9D9D9)),
            ) {
                moveTo(24.25f, 32f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveToRelative(0f, -19f)
                arcToRelative(6.36f, 6.36f, 0f, false, true, 6.25f, 6.25f)
                curveToRelative(0f, 2.12f, -0.77f, 3.47f, -2.68f, 5.53f)
                lineToRelative(-1.01f, 1.08f)
                curveToRelative(-1.03f, 1.14f, -1.43f, 1.87f, -1.47f, 2.72f)
                verticalLineTo(28.87f)
                lineToRelative(-0.03f, 0.12f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.47f, -0.23f)
                curveToRelative(-0.01f, -1.79f, 0.67f, -3.01f, 2.3f, -4.79f)
                lineToRelative(1.03f, -1.1f)
                curveTo(27.53f, 21.39f, 28f, 20.5f, 28f, 19.26f)
                arcToRelative(3.87f, 3.87f, 0f, false, false, -3.75f, -3.75f)
                arcToRelative(3.88f, 3.88f, 0f, false, false, -3.74f, 3.56f)
                lineToRelative(-0.02f, 0.32f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.49f, -0.13f)
                arcTo(6.37f, 6.37f, 0f, false, true, 24.25f, 13f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFCCEAFF), start = Offset(19.09f, 13.39f), end = Offset(25.23f, 35.86f), tileMode = TileMode.Clamp),
            ) {
                moveTo(24.25f, 32f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveToRelative(0f, -19f)
                arcToRelative(6.36f, 6.36f, 0f, false, true, 6.25f, 6.25f)
                curveToRelative(0f, 2.12f, -0.77f, 3.47f, -2.68f, 5.53f)
                lineToRelative(-1.01f, 1.08f)
                curveToRelative(-1.03f, 1.14f, -1.43f, 1.87f, -1.47f, 2.72f)
                verticalLineTo(28.87f)
                lineToRelative(-0.03f, 0.12f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.47f, -0.23f)
                curveToRelative(-0.01f, -1.79f, 0.67f, -3.01f, 2.3f, -4.79f)
                lineToRelative(1.03f, -1.1f)
                curveTo(27.53f, 21.39f, 28f, 20.5f, 28f, 19.26f)
                arcToRelative(3.87f, 3.87f, 0f, false, false, -3.75f, -3.75f)
                arcToRelative(3.88f, 3.88f, 0f, false, false, -3.74f, 3.56f)
                lineToRelative(-0.02f, 0.32f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.49f, -0.13f)
                arcTo(6.37f, 6.37f, 0f, false, true, 24.25f, 13f)
                close()
            }
        }.build()
        return _QuestionCircle48!!
    }

@Suppress("ObjectPropertyName")
private var _QuestionCircle48: ImageVector? = null
