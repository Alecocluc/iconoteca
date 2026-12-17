package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextDirectionRotate45Right16: ImageVector
    get() {
        if (_TextDirectionRotate45Right16 != null) {
            return _TextDirectionRotate45Right16!!
        }
        _TextDirectionRotate45Right16 = ImageVector.Builder(
            name = "TextDirectionRotate45Right16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.15f, 6.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineTo(9f, 13.29f)
                verticalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1.3f)
                lineTo(1.14f, 6.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveToRelative(9.5f, -0.5f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineTo(14f, 8.29f)
                verticalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1.3f)
                lineToRelative(-2.65f, -2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveToRelative(-0.29f, -4.63f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.6f, 0.69f)
                lineToRelative(-3f, 6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.91f, -0.42f)
                lineToRelative(0.9f, -1.95f)
                lineToRelative(-1.8f, -1.79f)
                lineToRelative(-1.94f, 0.9f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.42f, -0.9f)
                lineToRelative(6.5f, -3f)
                lineToRelative(0.07f, -0.03f)
                close()
                moveTo(7.13f, 3.6f)
                lineToRelative(1.26f, 1.26f)
                lineToRelative(1.09f, -2.35f)
                lineToRelative(-2.35f, 1.09f)
                close()
            }
        }.build()
        return _TextDirectionRotate45Right16!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionRotate45Right16: ImageVector? = null
