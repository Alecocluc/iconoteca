package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarArrowRightStart24: ImageVector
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
                curveToRelative(0.5f, -1f, 1.93f, -1f, 2.42f, 0f)
                lineToRelative(2.36f, 4.78f)
                lineToRelative(5.27f, 0.77f)
                curveToRelative(1.1f, 0.16f, 1.55f, 1.52f, 0.75f, 2.3f)
                lineToRelative(-3.82f, 3.72f)
                lineToRelative(0.9f, 5.25f)
                arcToRelative(1.35f, 1.35f, 0f, false, true, -1.95f, 1.42f)
                lineToRelative(-3.96f, -2.08f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -9.44f, -7.43f)
                lineToRelative(-0.9f, -0.88f)
                curveToRelative(-0.81f, -0.78f, -0.37f, -2.14f, 0.74f, -2.3f)
                lineToRelative(5.27f, -0.77f)
                lineTo(10.8f, 3.1f)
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
