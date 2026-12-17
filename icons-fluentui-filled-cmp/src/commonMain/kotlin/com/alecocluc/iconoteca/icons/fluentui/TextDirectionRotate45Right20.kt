package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextDirectionRotate45Right20: ImageVector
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
                moveTo(17.25f, 8f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                horizontalLineToRelative(0.69f)
                lineToRelative(-2.22f, -2.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(2.22f, 2.22f)
                verticalLineToRelative(-0.7f)
                curveToRelative(0f, -0.4f, 0.34f, -0.74f, 0.75f, -0.74f)
                close()
                moveToRelative(-3.83f, -4.91f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1f, -1.01f)
                lineToRelative(-8f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.67f, 1.34f)
                lineToRelative(2.18f, -1.1f)
                lineToRelative(1.9f, 1.91f)
                lineToRelative(-1.1f, 2.18f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.35f, 0.68f)
                lineToRelative(4f, -8f)
                close()
                moveTo(9.88f, 6.82f)
                lineToRelative(-1.2f, -1.2f)
                lineToRelative(2.4f, -1.2f)
                lineToRelative(-1.2f, 2.4f)
                close()
                moveTo(12f, 14.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(0.69f)
                lineTo(3.28f, 8.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(7.22f, 7.22f)
                horizontalLineToRelative(-0.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _TextDirectionRotate45Right20!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionRotate45Right20: ImageVector? = null
