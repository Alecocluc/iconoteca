package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextDirectionRotate90Right16: ImageVector
    get() {
        if (_TextDirectionRotate90Right16 != null) {
            return _TextDirectionRotate90Right16!!
        }
        _TextDirectionRotate90Right16 = ImageVector.Builder(
            name = "TextDirectionRotate90Right16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.25f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(8.69f)
                lineToRelative(0.72f, -0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                lineToRelative(-2f, 2f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(0.72f, 0.72f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(6.5f, 6f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.69f)
                lineToRelative(0.72f, -0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                lineToRelative(-2f, 2f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(0.72f, 0.72f)
                verticalLineTo(8.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(-4.2f, -5.51f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.96f, -0.44f)
                lineToRelative(6f, 2.25f)
                lineToRelative(0.1f, 0.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, 1.35f)
                lineToRelative(-6f, 2.25f)
                arcTo(0.75f, 0.75f, 0f, false, true, 7f, 6.55f)
                lineToRelative(1.51f, -0.57f)
                verticalLineTo(4.02f)
                lineToRelative(-1.51f, -0.57f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.44f, -0.96f)
                close()
                moveTo(10f, 5.42f)
                lineTo(11.11f, 5f)
                lineTo(10f, 4.58f)
                verticalLineToRelative(0.84f)
                close()
            }
        }.build()
        return _TextDirectionRotate90Right16!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionRotate90Right16: ImageVector? = null
