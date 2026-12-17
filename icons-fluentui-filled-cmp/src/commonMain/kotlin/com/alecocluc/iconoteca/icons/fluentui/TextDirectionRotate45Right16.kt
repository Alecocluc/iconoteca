package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextDirectionRotate45Right16: ImageVector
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
                moveTo(1.22f, 6.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(6.22f, 6.22f)
                verticalLineToRelative(-0.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.42f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(0.7f)
                lineTo(1.21f, 7.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveToRelative(9.5f, -0.5f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(1.72f, 1.72f)
                verticalLineToRelative(-0.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(0.7f)
                lineToRelative(-1.73f, -1.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveToRelative(-0.76f, -4.66f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, 0.98f)
                lineToRelative(-2.5f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.38f, -0.58f)
                lineToRelative(0.5f, -1.22f)
                lineToRelative(-1.8f, -1.8f)
                lineToRelative(-1.22f, 0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.58f, -1.38f)
                lineToRelative(6f, -2.5f)
                close()
                moveTo(7.26f, 3.8f)
                lineToRelative(0.93f, 0.94f)
                lineToRelative(0.67f, -1.6f)
                lineToRelative(-1.6f, 0.66f)
                close()
            }
        }.build()
        return _TextDirectionRotate45Right16!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionRotate45Right16: ImageVector? = null
