package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextDirectionRotate90Left16: ImageVector
    get() {
        if (_TextDirectionRotate90Left16 != null) {
            return _TextDirectionRotate90Left16!!
        }
        _TextDirectionRotate90Left16 = ImageVector.Builder(
            name = "TextDirectionRotate90Left16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.72f, 2.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(2f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineTo(5f, 4.56f)
                verticalLineToRelative(8.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(4.56f)
                lineToRelative(-0.72f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(2f, -2f)
                close()
                moveToRelative(2.83f, 6.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.96f, -0.44f)
                lineToRelative(6f, 2.25f)
                lineToRelative(0.1f, 0.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, 1.35f)
                lineToRelative(-6f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.52f, -1.4f)
                lineToRelative(1.51f, -0.57f)
                verticalLineToRelative(-1.96f)
                lineToRelative(-1.51f, -0.57f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.44f, -0.96f)
                close()
                moveTo(10f, 11.42f)
                lineToRelative(1.11f, -0.42f)
                lineToRelative(-1.11f, -0.42f)
                verticalLineToRelative(0.84f)
                close()
                moveToRelative(0.22f, -9.2f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(2f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-0.72f, -0.72f)
                verticalLineToRelative(2.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(4.56f)
                lineToRelative(-0.72f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(2f, -2f)
                close()
            }
        }.build()
        return _TextDirectionRotate90Left16!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionRotate90Left16: ImageVector? = null
