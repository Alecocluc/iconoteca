package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarArrowRightStart24: ImageVector
    get() {
        if (_StarArrowRightStart24 != null) {
            return _StarArrowRightStart24!!
        }
        _StarArrowRightStart24 = ImageVector.Builder(
            name = "StarArrowRightStart24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.79f, 3.1f)
                curveToRelative(0.5f, -1f, 1.92f, -1f, 2.42f, 0f)
                lineToRelative(2.36f, 4.78f)
                lineToRelative(5.27f, 0.77f)
                curveToRelative(1.1f, 0.16f, 1.55f, 1.52f, 0.75f, 2.3f)
                lineToRelative(-3.82f, 3.72f)
                lineToRelative(0.9f, 5.25f)
                arcToRelative(1.35f, 1.35f, 0f, false, true, -1.96f, 1.42f)
                lineToRelative(-3.95f, -2.08f)
                curveToRelative(0.14f, -0.5f, 0.22f, -1.02f, 0.24f, -1.57f)
                lineToRelative(4.14f, 2.18f)
                lineToRelative(-0.86f, -5.03f)
                curveToRelative(-0.07f, -0.43f, 0.07f, -0.88f, 0.39f, -1.2f)
                lineToRelative(3.65f, -3.55f)
                lineToRelative(-5.05f, -0.74f)
                arcToRelative(1.35f, 1.35f, 0f, false, true, -1.01f, -0.74f)
                lineTo(12f, 4.04f)
                lineTo(9.74f, 8.6f)
                curveToRelative(-0.2f, 0.4f, -0.58f, 0.68f, -1.02f, 0.74f)
                lineToRelative(-5.05f, 0.74f)
                lineToRelative(1.16f, 1.13f)
                curveToRelative(-0.53f, 0.14f, -1.04f, 0.35f, -1.51f, 0.61f)
                lineToRelative(-0.91f, -0.88f)
                curveToRelative(-0.8f, -0.78f, -0.36f, -2.14f, 0.75f, -2.3f)
                lineToRelative(5.27f, -0.77f)
                lineToRelative(2.36f, -4.78f)
                close()
                moveTo(12f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveTo(3.5f, 17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4.8f)
                lineToRelative(-1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(8.29f, 17f)
                horizontalLineTo(3.5f)
                close()
            }
        }.build()
        return _StarArrowRightStart24!!
    }

@Suppress("ObjectPropertyName")
private var _StarArrowRightStart24: ImageVector? = null
