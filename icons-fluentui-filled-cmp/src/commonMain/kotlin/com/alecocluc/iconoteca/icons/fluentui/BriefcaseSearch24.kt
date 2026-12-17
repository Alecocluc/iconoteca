package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BriefcaseSearch24: ImageVector
    get() {
        if (_BriefcaseSearch24 != null) {
            return _BriefcaseSearch24!!
        }
        _BriefcaseSearch24 = ImageVector.Builder(
            name = "BriefcaseSearch24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 12f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 3.67f, 7.1f)
                lineToRelative(2.61f, 2.62f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-2.61f, -2.61f)
                arcTo(4.5f, 4.5f, 0f, true, true, 5.5f, 12f)
                close()
                moveTo(22f, 17.75f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-6.28f)
                lineToRelative(-2.04f, -2.05f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, 0.35f, -3.97f)
                arcTo(1f, 1f, 0f, false, false, 11f, 15f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                horizontalLineToRelative(4.75f)
                curveToRelative(1.26f, 0f, 2.4f, -0.5f, 3.25f, -1.29f)
                verticalLineToRelative(5.04f)
                close()
                moveTo(5.5f, 13.5f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveTo(13.75f, 2f)
                curveTo(14.99f, 2f, 16f, 3f, 16f, 4.25f)
                verticalLineTo(6f)
                horizontalLineToRelative(2.92f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -0.17f, 6.5f)
                horizontalLineTo(14f)
                verticalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(-0.73f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, -6.26f, -0.9f)
                arcTo(3.24f, 3.24f, 0f, false, true, 5.25f, 6f)
                horizontalLineTo(8f)
                verticalLineTo(4.25f)
                curveTo(8f, 3.01f, 9f, 2f, 10.25f, 2f)
                horizontalLineToRelative(3.5f)
                close()
                moveToRelative(-3.5f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(6f)
                horizontalLineToRelative(5f)
                verticalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _BriefcaseSearch24!!
    }

@Suppress("ObjectPropertyName")
private var _BriefcaseSearch24: ImageVector? = null
