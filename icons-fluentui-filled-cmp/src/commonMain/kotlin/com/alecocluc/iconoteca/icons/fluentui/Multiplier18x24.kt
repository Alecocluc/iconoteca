package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Multiplier18x24: ImageVector
    get() {
        if (_Multiplier18x24 != null) {
            return _Multiplier18x24!!
        }
        _Multiplier18x24 = ImageVector.Builder(
            name = "Multiplier18x24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 9.5f)
                curveToRelative(0f, 0.66f, -0.24f, 1.23f, -0.62f, 1.68f)
                arcTo(3.5f, 3.5f, 0f, false, true, 13f, 17.25f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -2.38f, -6.07f)
                arcTo(2.56f, 2.56f, 0f, false, true, 10f, 9.5f)
                curveToRelative(0f, -1.64f, 1.47f, -2.75f, 3f, -2.75f)
                reflectiveCurveToRelative(3f, 1.11f, 3f, 2.75f)
                close()
                moveToRelative(-3f, -0.75f)
                curveToRelative(-0.68f, 0f, -1f, 0.46f, -1f, 0.75f)
                curveToRelative(0f, 0.3f, 0.32f, 0.75f, 1f, 0.75f)
                curveToRelative(0.68f, 0f, 1f, -0.46f, 1f, -0.75f)
                curveToRelative(0f, -0.3f, -0.32f, -0.75f, -1f, -0.75f)
                close()
                moveToRelative(-1.5f, 5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                close()
                moveTo(7.75f, 17f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(9.54f, -4.7f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                lineToRelative(0.79f, 0.79f)
                lineToRelative(0.8f, -0.8f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.42f)
                lineToRelative(-0.79f, 0.79f)
                lineToRelative(0.8f, 0.8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.4f)
                lineToRelative(-0.79f, -0.79f)
                lineToRelative(-0.8f, 0.8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.42f)
                lineToRelative(0.79f, -0.79f)
                lineToRelative(-0.8f, -0.8f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                close()
                moveTo(6f, 7.9f)
                arcToRelative(1f, 1f, 0f, false, false, -1.85f, -0.52f)
                lineToRelative(-0.08f, 0.12f)
                curveToRelative(-0.4f, 0.67f, -0.84f, 1.4f, -2.08f, 2.14f)
                arcTo(1f, 1f, 0f, true, false, 3f, 11.36f)
                curveToRelative(0.38f, -0.23f, 0.7f, -0.46f, 0.99f, -0.69f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                verticalLineTo(7.9f)
                close()
            }
        }.build()
        return _Multiplier18x24!!
    }

@Suppress("ObjectPropertyName")
private var _Multiplier18x24: ImageVector? = null
