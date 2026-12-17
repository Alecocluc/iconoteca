package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleCommunityAdd28: ImageVector
    get() {
        if (_PeopleCommunityAdd28 != null) {
            return _PeopleCommunityAdd28!!
        }
        _PeopleCommunityAdd28 = ImageVector.Builder(
            name = "PeopleCommunityAdd28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(2f, 9.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
                moveTo(22.5f, 6f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveToRelative(-11.75f, 7f)
                curveTo(9.78f, 13f, 9f, 13.78f, 9f, 14.75f)
                verticalLineTo(20f)
                arcToRelative(5f, 5f, 0f, false, false, 5.48f, 4.98f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 3.8f, -11.64f)
                arcToRelative(1.74f, 1.74f, 0f, false, false, -1.03f, -0.34f)
                horizontalLineToRelative(-6.5f)
                close()
                moveTo(8f, 14.75f)
                lineToRelative(-4.7f, 1.26f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -1.24f, 2.15f)
                lineToRelative(0.84f, 3.14f)
                arcTo(5f, 5f, 0f, false, false, 10f, 24.46f)
                arcTo(5.99f, 5.99f, 0f, false, true, 8f, 20f)
                verticalLineToRelative(-5.25f)
                close()
                moveToRelative(19f, 5.75f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-6f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(20f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(20f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(21f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(21f)
                verticalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _PeopleCommunityAdd28!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleCommunityAdd28: ImageVector? = null
