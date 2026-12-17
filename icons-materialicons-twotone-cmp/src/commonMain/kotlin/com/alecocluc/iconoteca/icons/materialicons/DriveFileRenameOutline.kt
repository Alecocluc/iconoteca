package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.DriveFileRenameOutline: ImageVector
    get() {
        if (_DriveFileRenameOutline != null) {
            return _DriveFileRenameOutline!!
        }
        _DriveFileRenameOutline = ImageVector.Builder(
            name = "DriveFileRenameOutline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12.06f, 10.02f)
                lineTo(5f, 17.08f)
                verticalLineTo(18f)
                horizontalLineToRelative(0.92f)
                lineToRelative(7.06f, -7.06f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15f, 16f)
                lineToRelative(-4f, 4f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(-2.94f, -8.81f)
                lineTo(3f, 16.25f)
                verticalLineTo(20f)
                horizontalLineToRelative(3.75f)
                lineToRelative(9.06f, -9.06f)
                lineToRelative(-3.75f, -3.75f)
                close()
                moveTo(5.92f, 18f)
                horizontalLineTo(5f)
                verticalLineToRelative(-0.92f)
                lineToRelative(7.06f, -7.06f)
                lineToRelative(0.92f, 0.92f)
                lineTo(5.92f, 18f)
                close()
                moveToRelative(12.79f, -9.96f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineToRelative(-2.34f, -2.34f)
                arcToRelative(1.001f, 1.001f, 0f, false, false, -1.41f, 0f)
                lineToRelative(-1.83f, 1.83f)
                lineToRelative(3.75f, 3.75f)
                lineToRelative(1.83f, -1.83f)
                close()
            }
        }.build()
        return _DriveFileRenameOutline!!
    }

@Suppress("ObjectPropertyName")
private var _DriveFileRenameOutline: ImageVector? = null
