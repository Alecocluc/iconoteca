package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BriefcaseSearch20: ImageVector
    get() {
        if (_BriefcaseSearch20 != null) {
            return _BriefcaseSearch20!!
        }
        _BriefcaseSearch20 = ImageVector.Builder(
            name = "BriefcaseSearch20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 10f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 2.8f, 5.6f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineTo(6.6f, 16.3f)
                arcTo(3.5f, 3.5f, 0f, true, true, 4.5f, 10f)
                close()
                moveTo(18f, 14f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineToRelative(-4.88f)
                lineToRelative(-1.56f, -1.56f)
                arcTo(4.48f, 4.48f, 0f, false, false, 8.97f, 13f)
                horizontalLineToRelative(1.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(4f)
                curveToRelative(1.2f, 0f, 2.27f, -0.53f, 3f, -1.36f)
                verticalLineTo(14f)
                close()
                moveTo(4.5f, 11f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveToRelative(6.75f, -9f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(5f)
                horizontalLineToRelative(2f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(-0.76f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -5.83f, -1.49f)
                arcTo(3f, 3f, 0f, false, true, 5f, 5f)
                horizontalLineToRelative(2f)
                verticalLineTo(3.75f)
                curveTo(7f, 2.78f, 7.78f, 2f, 8.75f, 2f)
                horizontalLineToRelative(2.5f)
                close()
                moveToRelative(-2.5f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(5f)
                horizontalLineToRelative(4f)
                verticalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _BriefcaseSearch20!!
    }

@Suppress("ObjectPropertyName")
private var _BriefcaseSearch20: ImageVector? = null
