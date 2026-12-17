package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarCheckmark24: ImageVector
    get() {
        if (_StarCheckmark24 != null) {
            return _StarCheckmark24!!
        }
        _StarCheckmark24 = ImageVector.Builder(
            name = "StarCheckmark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.2f, 3.1f)
                curveToRelative(-0.49f, -1f, -1.92f, -1f, -2.41f, 0f)
                lineTo(8.43f, 7.88f)
                lineToRelative(-5.27f, 0.77f)
                arcToRelative(1.35f, 1.35f, 0f, false, false, -0.75f, 2.3f)
                lineToRelative(3.81f, 3.72f)
                lineToRelative(-0.9f, 5.25f)
                arcToRelative(1.35f, 1.35f, 0f, false, false, 1.96f, 1.42f)
                lineToRelative(3.96f, -2.08f)
                arcTo(6.5f, 6.5f, 0f, false, true, 11f, 17.7f)
                lineToRelative(-4.15f, 2.18f)
                lineToRelative(0.87f, -5.03f)
                curveToRelative(0.07f, -0.43f, -0.07f, -0.88f, -0.4f, -1.2f)
                lineTo(3.68f, 10.1f)
                lineToRelative(5.05f, -0.74f)
                curveToRelative(0.44f, -0.06f, 0.82f, -0.34f, 1.02f, -0.73f)
                lineTo(12f, 4.04f)
                lineToRelative(2.26f, 4.58f)
                curveToRelative(0.2f, 0.4f, 0.57f, 0.67f, 1.01f, 0.73f)
                lineToRelative(5.05f, 0.74f)
                lineToRelative(-1.15f, 1.13f)
                curveToRelative(0.53f, 0.14f, 1.04f, 0.35f, 1.51f, 0.61f)
                lineToRelative(0.9f, -0.88f)
                curveToRelative(0.8f, -0.78f, 0.37f, -2.14f, -0.74f, -2.3f)
                lineToRelative(-5.27f, -0.77f)
                lineTo(13.2f, 3.1f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-2.15f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-3.65f, 3.64f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _StarCheckmark24!!
    }

@Suppress("ObjectPropertyName")
private var _StarCheckmark24: ImageVector? = null
