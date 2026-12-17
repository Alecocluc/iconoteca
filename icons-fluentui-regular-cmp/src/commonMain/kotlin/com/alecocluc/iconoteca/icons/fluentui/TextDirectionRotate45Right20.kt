package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextDirectionRotate45Right20: ImageVector
    get() {
        if (_TextDirectionRotate45Right20 != null) {
            return _TextDirectionRotate45Right20!!
        }
        _TextDirectionRotate45Right20 = ImageVector.Builder(
            name = "TextDirectionRotate45Right20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(1.8f)
                lineToRelative(-3.15f, -3.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(16.29f, 11f)
                horizontalLineTo(14.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(-5.05f, -5.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.67f, -0.67f)
                lineToRelative(-8f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.45f, 0.9f)
                lineToRelative(2.34f, -1.18f)
                lineToRelative(2.15f, 2.16f)
                lineToRelative(-1.17f, 2.35f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.9f, 0.44f)
                lineToRelative(4f, -8f)
                close()
                moveTo(9.7f, 7f)
                lineTo(8f, 5.3f)
                lineToRelative(3.37f, -1.68f)
                lineTo(9.7f, 6.99f)
                close()
                moveToRelative(2.3f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(1.8f)
                lineTo(2.85f, 8.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(10.29f, 17f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _TextDirectionRotate45Right20!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionRotate45Right20: ImageVector? = null
