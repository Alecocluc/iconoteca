package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlashAdd20: ImageVector
    get() {
        if (_FlashAdd20 != null) {
            return _FlashAdd20!!
        }
        _FlashAdd20 = ImageVector.Builder(
            name = "FlashAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.21f, 2f)
                curveToRelative(-0.47f, 0f, -0.89f, 0.31f, -1.02f, 0.77f)
                lineToRelative(-2.25f, 7.87f)
                curveToRelative(-0.2f, 0.68f, 0.32f, 1.36f, 1.02f, 1.36f)
                horizontalLineToRelative(1.27f)
                lineToRelative(-1.17f, 4.68f)
                curveToRelative(-0.26f, 1.05f, 1.04f, 1.78f, 1.8f, 1f)
                lineToRelative(2.21f, -2.27f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 6.22f, -6.35f)
                lineToRelative(0.24f, -0.24f)
                curveToRelative(0.65f, -0.68f, 0.19f, -1.82f, -0.76f, -1.82f)
                horizontalLineToRelative(-2.56f)
                lineToRelative(1.26f, -3.6f)
                curveToRelative(0.23f, -0.69f, -0.28f, -1.4f, -1f, -1.4f)
                horizontalLineTo(7.2f)
                close()
                moveTo(17f, 18.24f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -5f, -7.48f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 5f, 7.48f)
                close()
                moveToRelative(-2.15f, -6.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.85f, 0.36f)
                verticalLineTo(14f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, -0.35f)
                close()
            }
        }.build()
        return _FlashAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _FlashAdd20: ImageVector? = null
