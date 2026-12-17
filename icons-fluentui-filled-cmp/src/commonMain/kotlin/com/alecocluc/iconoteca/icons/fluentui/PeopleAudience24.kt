package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleAudience24: ImageVector
    get() {
        if (_PeopleAudience24 != null) {
            return _PeopleAudience24!!
        }
        _PeopleAudience24 = ImageVector.Builder(
            name = "PeopleAudience24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.75f, 10f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(16f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(-4.25f)
                curveToRelative(0f, -0.97f, 0.79f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(5.5f)
                close()
                moveTo(22f, 11.75f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-3.38f)
                curveToRelative(0.4f, 0.47f, 0.63f, 1.08f, 0.63f, 1.75f)
                verticalLineTo(16f)
                horizontalLineToRelative(3.75f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-3.5f)
                close()
                moveTo(6.5f, 15f)
                verticalLineToRelative(-3.25f)
                lineToRelative(0.01f, -0.22f)
                curveToRelative(0.05f, -0.58f, 0.27f, -1.1f, 0.62f, -1.53f)
                horizontalLineTo(3.61f)
                curveToRelative(-0.9f, 0.08f, -1.61f, 0.83f, -1.61f, 1.75f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(6.5f)
                verticalLineToRelative(-1f)
                close()
                moveTo(12f, 3f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -6f)
                close()
                moveToRelative(6.5f, 1f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                close()
                moveToRelative(-13f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                close()
                moveTo(2f, 17.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(18.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(0.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 18.25f, 22f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 18.25f)
                verticalLineToRelative(-0.5f)
                close()
            }
        }.build()
        return _PeopleAudience24!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleAudience24: ImageVector? = null
