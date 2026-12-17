package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NotebookSectionArrowRight24: ImageVector
    get() {
        if (_NotebookSectionArrowRight24 != null) {
            return _NotebookSectionArrowRight24!!
        }
        _NotebookSectionArrowRight24 = ImageVector.Builder(
            name = "NotebookSectionArrowRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.65f, 2f)
                horizontalLineToRelative(0.1f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(8.33f)
                curveToRelative(-0.52f, 0.08f, -1.03f, 0.22f, -1.5f, 0.42f)
                verticalLineToRelative(-6f)
                horizontalLineTo(9.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(1.83f)
                curveToRelative(0.08f, 0.52f, 0.22f, 1.02f, 0.42f, 1.5f)
                horizontalLineTo(9.25f)
                curveTo(8.01f, 20f, 7f, 18.99f, 7f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(7f, 5.01f, 8f, 4f, 9.25f, 4f)
                horizontalLineTo(15f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.38f, 0.28f, -0.7f, 0.65f, -0.74f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-8.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4.8f)
                lineToRelative(-1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(19.29f, 17f)
                horizontalLineTo(14.5f)
                close()
            }
        }.build()
        return _NotebookSectionArrowRight24!!
    }

@Suppress("ObjectPropertyName")
private var _NotebookSectionArrowRight24: ImageVector? = null
