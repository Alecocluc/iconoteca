package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowUpload20: ImageVector
    get() {
        if (_ArrowUpload20 != null) {
            return _ArrowUpload20!!
        }
        _ArrowUpload20 = ImageVector.Builder(
            name = "ArrowUpload20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(15f)
                arcTo(0.75f, 0.75f, 0f, false, false, 15f, 2f)
                horizontalLineTo(4.5f)
                close()
                moveToRelative(6f, 15.35f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, -0.1f)
                verticalLineTo(7.05f)
                lineToRelative(-2.97f, 2.98f)
                lineToRelative(-0.08f, 0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, -1.14f)
                lineToRelative(4.29f, -4.28f)
                arcToRelative(0.73f, 0.73f, 0f, false, true, 0.26f, -0.15f)
                lineToRelative(0.08f, -0.02f)
                lineToRelative(0.15f, -0.02f)
                horizontalLineToRelative(0.06f)
                lineToRelative(0.07f, 0.01f)
                lineToRelative(0.12f, 0.03f)
                lineToRelative(0.09f, 0.04f)
                lineToRelative(0.04f, 0.02f)
                lineToRelative(0.09f, 0.06f)
                lineToRelative(0.07f, 0.06f)
                lineToRelative(4.24f, 4.26f)
                lineToRelative(0.07f, 0.08f)
                curveToRelative(0.22f, 0.3f, 0.2f, 0.71f, -0.07f, 0.98f)
                lineToRelative(-0.08f, 0.07f)
                curveToRelative(-0.3f, 0.22f, -0.72f, 0.2f, -0.98f, -0.07f)
                lineTo(10.5f, 7.05f)
                verticalLineTo(17.35f)
                close()
            }
        }.build()
        return _ArrowUpload20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpload20: ImageVector? = null
