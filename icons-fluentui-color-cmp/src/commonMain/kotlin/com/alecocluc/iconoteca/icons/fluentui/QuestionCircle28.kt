package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.QuestionCircle28: ImageVector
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
                fill = SolidColor(Color(0xFF212121)),
            ) {
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, true, true, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF2764E7), start = Offset(2f, 2f), end = Offset(26f, 26f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, true, true, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFD9D9D9)),
            ) {
                moveTo(14f, 18.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
                moveToRelative(0f, -11.75f)
                arcToRelative(3.85f, 3.85f, 0f, false, true, 3.75f, 3.75f)
                curveToRelative(0f, 1.43f, -0.47f, 2.27f, -1.55f, 3.3f)
                lineTo(16f, 14f)
                lineToRelative(-0.2f, 0.19f)
                curveToRelative(-0.8f, 0.74f, -1.05f, 1.12f, -1.05f, 1.82f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                curveToRelative(0f, -1.15f, 0.4f, -1.84f, 1.34f, -2.75f)
                lineToRelative(0.57f, -0.52f)
                curveToRelative(0.81f, -0.78f, 1.09f, -1.29f, 1.09f, -2.23f)
                curveToRelative(0f, -1.18f, -1.1f, -2.25f, -2.25f, -2.25f)
                arcToRelative(2.36f, 2.36f, 0f, false, false, -2.25f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                arcTo(3.85f, 3.85f, 0f, false, true, 14f, 6.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFCCEAFF), start = Offset(10.91f, 7f), end = Offset(15.15f, 21.39f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 18.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
                moveToRelative(0f, -11.75f)
                arcToRelative(3.85f, 3.85f, 0f, false, true, 3.75f, 3.75f)
                curveToRelative(0f, 1.43f, -0.47f, 2.27f, -1.55f, 3.3f)
                lineTo(16f, 14f)
                lineToRelative(-0.2f, 0.19f)
                curveToRelative(-0.8f, 0.74f, -1.05f, 1.12f, -1.05f, 1.82f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                curveToRelative(0f, -1.15f, 0.4f, -1.84f, 1.34f, -2.75f)
                lineToRelative(0.57f, -0.52f)
                curveToRelative(0.81f, -0.78f, 1.09f, -1.29f, 1.09f, -2.23f)
                curveToRelative(0f, -1.18f, -1.1f, -2.25f, -2.25f, -2.25f)
                arcToRelative(2.36f, 2.36f, 0f, false, false, -2.25f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                arcTo(3.85f, 3.85f, 0f, false, true, 14f, 6.75f)
                close()
            }
        }.build()
        return _QuestionCircle28!!
    }

@Suppress("ObjectPropertyName")
private var _QuestionCircle28: ImageVector? = null
