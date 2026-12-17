package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarArrowRightEnd24: ImageVector
    get() {
        if (_StarArrowRightEnd24 != null) {
            return _StarArrowRightEnd24!!
        }
        _StarArrowRightEnd24 = ImageVector.Builder(
            name = "StarArrowRightEnd24",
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
                lineToRelative(-0.9f, 0.88f)
                arcToRelative(6.46f, 6.46f, 0f, false, false, -1.52f, -0.62f)
                lineToRelative(1.15f, -1.12f)
                lineToRelative(-5.05f, -0.74f)
                arcToRelative(1.35f, 1.35f, 0f, false, true, -1.01f, -0.74f)
                lineTo(12f, 4.04f)
                lineTo(9.74f, 8.6f)
                curveToRelative(-0.2f, 0.4f, -0.58f, 0.68f, -1.02f, 0.74f)
                lineToRelative(-5.05f, 0.74f)
                lineToRelative(3.66f, 3.56f)
                curveToRelative(0.32f, 0.3f, 0.46f, 0.76f, 0.39f, 1.2f)
                lineToRelative(-0.87f, 5.02f)
                lineTo(11f, 17.7f)
                curveToRelative(0.02f, 0.54f, 0.1f, 1.07f, 0.24f, 1.57f)
                lineToRelative(-3.96f, 2.08f)
                arcToRelative(1.35f, 1.35f, 0f, false, true, -1.96f, -1.42f)
                lineToRelative(0.9f, -5.25f)
                lineToRelative(-3.81f, -3.72f)
                curveToRelative(-0.8f, -0.78f, -0.36f, -2.14f, 0.75f, -2.3f)
                lineToRelative(5.27f, -0.77f)
                lineToRelative(2.36f, -4.78f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-8.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4.8f)
                lineToRelative(-1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(19.29f, 17f)
                horizontalLineTo(14.5f)
                close()
            }
        }.build()
        return _StarArrowRightEnd24!!
    }

@Suppress("ObjectPropertyName")
private var _StarArrowRightEnd24: ImageVector? = null
