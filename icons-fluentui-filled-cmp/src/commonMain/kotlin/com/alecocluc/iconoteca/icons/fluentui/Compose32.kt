package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Compose32: ImageVector
    get() {
        if (_Compose32 != null) {
            return _Compose32!!
        }
        _Compose32 = ImageVector.Builder(
            name = "Compose32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 4f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-10f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(15.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-10f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                verticalLineToRelative(10f)
                arcTo(4.75f, 4.75f, 0f, false, true, 23.25f, 29f)
                horizontalLineTo(7.75f)
                arcTo(4.75f, 4.75f, 0f, false, true, 3f, 24.25f)
                verticalLineTo(8.75f)
                arcTo(4.75f, 4.75f, 0f, false, true, 7.75f, 4f)
                horizontalLineToRelative(10f)
                close()
                moveToRelative(9.12f, -0.63f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 1.76f)
                lineTo(14.65f, 19.12f)
                lineTo(12f, 20f)
                lineToRelative(0.88f, -2.65f)
                lineTo(26.87f, 3.37f)
                close()
            }
        }.build()
        return _Compose32!!
    }

@Suppress("ObjectPropertyName")
private var _Compose32: ImageVector? = null
