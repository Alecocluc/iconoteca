package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BriefcaseMedical24: ImageVector
    get() {
        if (_BriefcaseMedical24 != null) {
            return _BriefcaseMedical24!!
        }
        _BriefcaseMedical24 = ImageVector.Builder(
            name = "BriefcaseMedical24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.75f, 2f)
                curveTo(14.99f, 2f, 16f, 3f, 16f, 4.25f)
                verticalLineTo(6f)
                horizontalLineToRelative(2.75f)
                curveTo(20.55f, 6f, 22f, 7.46f, 22f, 9.25f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 17.75f)
                verticalLineToRelative(-8.5f)
                curveTo(2f, 7.45f, 3.46f, 6f, 5.25f, 6f)
                horizontalLineTo(8f)
                verticalLineTo(4.25f)
                curveTo(8f, 3.01f, 9f, 2f, 10.25f, 2f)
                horizontalLineToRelative(3.5f)
                close()
                moveToRelative(-8.5f, 5.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(5.25f)
                close()
                moveTo(12f, 9.75f)
                curveToRelative(0.39f, 0f, 0.7f, 0.3f, 0.75f, 0.67f)
                verticalLineToRelative(2.08f)
                horizontalLineToRelative(2.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.08f)
                verticalLineToRelative(2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, -0.67f)
                close()
                moveTo(10.25f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(6f)
                horizontalLineToRelative(5f)
                verticalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _BriefcaseMedical24!!
    }

@Suppress("ObjectPropertyName")
private var _BriefcaseMedical24: ImageVector? = null
