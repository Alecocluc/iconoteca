package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonBriefcase24: ImageVector
    get() {
        if (_PersonBriefcase24 != null) {
            return _PersonBriefcase24!!
        }
        _PersonBriefcase24 = ImageVector.Builder(
            name = "PersonBriefcase24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.25f, 12f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(15f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(0.5f)
                verticalLineToRelative(-1.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(3.5f)
                close()
                moveToRelative(-3.5f, 1.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineTo(15f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-1.25f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                horizontalLineToRelative(-3.5f)
                close()
                moveToRelative(-2.75f, 0.55f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.79f, 1.45f)
                horizontalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(0.58f)
                curveToRelative(0f, 0.53f, 0.2f, 1.05f, 0.54f, 1.46f)
                curveTo(5.3f, 19.75f, 7.26f, 20.5f, 10f, 20.5f)
                curveToRelative(0.35f, 0f, 0.68f, -0.01f, 1f, -0.04f)
                verticalLineToRelative(1.04f)
                curveToRelative(0f, 0.16f, 0.02f, 0.31f, 0.04f, 0.46f)
                curveToRelative(-0.33f, 0.03f, -0.68f, 0.04f, -1.04f, 0.04f)
                curveToRelative(-3.15f, 0f, -5.53f, -0.9f, -7.1f, -2.74f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -0.9f, -2.43f)
                verticalLineToRelative(-0.58f)
                curveTo(2f, 15f, 3.01f, 14f, 4.25f, 14f)
                horizontalLineTo(13f)
                verticalLineToRelative(0.05f)
                close()
                moveTo(10f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
            }
        }.build()
        return _PersonBriefcase24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonBriefcase24: ImageVector? = null
