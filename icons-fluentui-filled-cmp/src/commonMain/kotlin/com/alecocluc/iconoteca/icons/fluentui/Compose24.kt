package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Compose24: ImageVector
    get() {
        if (_Compose24 != null) {
            return _Compose24!!
        }
        _Compose24 = ImageVector.Builder(
            name = "Compose24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(6.5f)
                curveTo(5.67f, 6f, 5f, 6.67f, 5f, 7.5f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(10f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(11f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(6.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-10f)
                arcTo(3.5f, 3.5f, 0f, false, true, 3f, 17.5f)
                verticalLineToRelative(-10f)
                arcTo(3.5f, 3.5f, 0f, false, true, 6.5f, 4f)
                horizontalLineTo(13f)
                close()
                moveToRelative(6.3f, -0.7f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.4f)
                lineToRelative(-9.58f, 9.6f)
                lineTo(9f, 15f)
                lineToRelative(0.7f, -2.12f)
                lineToRelative(9.6f, -9.59f)
                close()
            }
        }.build()
        return _Compose24!!
    }

@Suppress("ObjectPropertyName")
private var _Compose24: ImageVector? = null
