package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderPerson32: ImageVector
    get() {
        if (_FolderPerson32 != null) {
            return _FolderPerson32!!
        }
        _FolderPerson32 = ImageVector.Builder(
            name = "FolderPerson32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 11f)
                verticalLineTo(8.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 6f)
                horizontalLineToRelative(3.96f)
                curveToRelative(0.4f, 0f, 0.78f, 0.16f, 1.07f, 0.44f)
                lineToRelative(2.06f, 2.06f)
                lineToRelative(-2.06f, 2.06f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.07f, 0.44f)
                horizontalLineTo(4f)
                close()
                moveToRelative(2.5f, -7f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 8.5f)
                verticalLineToRelative(15f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 28f)
                horizontalLineToRelative(11.11f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -2f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 23.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(6.46f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 2.48f, -1.03f)
                lineTo(15.4f, 9.5f)
                horizontalLineTo(25.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 28f, 12f)
                verticalLineToRelative(3.5f)
                arcToRelative(5f, 5f, 0f, false, true, 1.98f, 3.5f)
                horizontalLineTo(30f)
                verticalLineToRelative(-7f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, -4.5f)
                horizontalLineTo(15.41f)
                lineToRelative(-2.47f, -2.47f)
                arcTo(3.5f, 3.5f, 0f, false, false, 10.46f, 4f)
                horizontalLineTo(6.5f)
                close()
                moveToRelative(22f, 15.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
                moveToRelative(2.5f, 7.44f)
                curveToRelative(0f, 2.02f, -1.71f, 4.06f, -6f, 4.06f)
                reflectiveCurveToRelative(-6f, -2.03f, -6f, -4.06f)
                arcToRelative(2.43f, 2.43f, 0f, false, true, 2.42f, -2.44f)
                horizontalLineToRelative(7.16f)
                curveToRelative(1.34f, 0f, 2.42f, 1.1f, 2.42f, 2.44f)
                close()
            }
        }.build()
        return _FolderPerson32!!
    }

@Suppress("ObjectPropertyName")
private var _FolderPerson32: ImageVector? = null
