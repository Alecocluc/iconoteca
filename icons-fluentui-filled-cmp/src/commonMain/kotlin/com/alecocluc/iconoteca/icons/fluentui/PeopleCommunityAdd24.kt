package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleCommunityAdd24: ImageVector
    get() {
        if (_PeopleCommunityAdd24 != null) {
            return _PeopleCommunityAdd24!!
        }
        _PeopleCommunityAdd24 = ImageVector.Builder(
            name = "PeopleCommunityAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.75f, 6.25f)
                arcToRelative(3.25f, 3.25f, 0f, true, true, 6.5f, 0f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -6.5f, 0f)
                close()
                moveTo(5f, 5f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveToRelative(14f, 0f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveToRelative(-9.75f, 6f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(3.75f)
                arcTo(4.5f, 4.5f, 0f, false, false, 12f, 21f)
                horizontalLineToRelative(0.02f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 3.65f, -9.74f)
                arcToRelative(1.74f, 1.74f, 0f, false, false, -0.92f, -0.26f)
                horizontalLineToRelative(-5.5f)
                close()
                moveToRelative(-2.64f, 0.98f)
                curveToRelative(-0.07f, 0.24f, -0.11f, 0.5f, -0.11f, 0.77f)
                verticalLineToRelative(3.75f)
                curveToRelative(0f, 1.72f, 0.8f, 3.26f, 2.03f, 4.27f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -5.76f, -3.1f)
                lineTo(2.06f, 15f)
                curveToRelative(-0.25f, -0.94f, 0.3f, -1.9f, 1.24f, -2.14f)
                lineToRelative(3.31f, -0.9f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveToRelative(-5f, 0.5f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(18f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(17f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                verticalLineTo(17f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(18f)
                close()
            }
        }.build()
        return _PeopleCommunityAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleCommunityAdd24: ImageVector? = null
