package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ReadAloud20: ImageVector
    get() {
        if (_ReadAloud20 != null) {
            return _ReadAloud20!!
        }
        _ReadAloud20 = ImageVector.Builder(
            name = "ReadAloud20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.06f, 2.26f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.68f, -0.2f)
                arcTo(9.7f, 9.7f, 0f, false, true, 18f, 9.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0.12f)
                arcToRelative(8.7f, 8.7f, 0f, false, false, -4.74f, -7.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.2f, -0.68f)
                close()
                moveToRelative(-3.6f, 2.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.92f, 0f)
                lineToRelative(-4.5f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.92f, 0.38f)
                lineToRelative(1.54f, -3.76f)
                verticalLineTo(12f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-0.07f)
                lineToRelative(1.54f, 3.76f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.92f, -0.38f)
                lineToRelative(-4.5f, -11f)
                close()
                moveTo(10.12f, 11f)
                horizontalLineTo(5.88f)
                lineTo(8f, 5.82f)
                lineTo(10.12f, 11f)
                close()
                moveToRelative(2.13f, -6.43f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.86f)
                arcToRelative(5.67f, 5.67f, 0f, false, true, 2.76f, 4.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.98f, -0.14f)
                arcToRelative(6.67f, 6.67f, 0f, false, false, -3.24f, -4.86f)
                close()
            }
        }.build()
        return _ReadAloud20!!
    }

@Suppress("ObjectPropertyName")
private var _ReadAloud20: ImageVector? = null
