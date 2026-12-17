package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Multiplier15x20: ImageVector
    get() {
        if (_Multiplier15x20 != null) {
            return _Multiplier15x20!!
        }
        _Multiplier15x20 = ImageVector.Builder(
            name = "Multiplier15x20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.66f, 6.03f)
                curveToRelative(0.2f, 0.06f, 0.34f, 0.26f, 0.34f, 0.47f)
                verticalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(7.96f)
                arcToRelative(6f, 6f, 0f, false, true, -1.24f, 0.97f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.52f, -0.86f)
                curveToRelative(0.94f, -0.56f, 1.31f, -1.1f, 1.64f, -1.57f)
                lineToRelative(0.22f, -0.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.56f, -0.17f)
                close()
                moveToRelative(3.84f, 0.43f)
                arcTo(0.5f, 0.5f, 0f, false, true, 9f, 6f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(9.46f)
                lineTo(9.3f, 8.93f)
                lineToRelative(1.28f, -0.15f)
                arcToRelative(2.62f, 2.62f, 0f, true, true, 0.3f, 5.22f)
                horizontalLineToRelative(-0.35f)
                curveToRelative(-0.8f, 0f, -1.55f, -0.31f, -2.1f, -0.87f)
                lineToRelative(-0.28f, -0.28f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(0.28f, 0.27f)
                curveToRelative(0.37f, 0.37f, 0.87f, 0.58f, 1.4f, 0.58f)
                horizontalLineToRelative(0.35f)
                arcToRelative(1.62f, 1.62f, 0f, true, false, -0.19f, -3.23f)
                lineTo(8.81f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.56f, -0.54f)
                lineToRelative(0.25f, -3f)
                close()
                moveToRelative(6.35f, 3.69f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(15.29f, 12f)
                lineToRelative(-1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(16f, 12.71f)
                lineToRelative(1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(16.71f, 12f)
                lineToRelative(1.14f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(16f, 11.29f)
                lineToRelative(-1.15f, -1.14f)
                close()
                moveTo(6.5f, 14f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
            }
        }.build()
        return _Multiplier15x20!!
    }

@Suppress("ObjectPropertyName")
private var _Multiplier15x20: ImageVector? = null
