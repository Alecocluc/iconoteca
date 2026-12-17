package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.DriveFileRename: ImageVector
    get() {
        if (_DriveFileRename != null) {
            return _DriveFileRename!!
        }
        _DriveFileRename = ImageVector.Builder(
            name = "DriveFileRename",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(434f, 700f)
                lineTo(720f, 700f)
                lineTo(720f, 640f)
                lineTo(494f, 640f)
                lineTo(434f, 700f)
                close()
                moveTo(240f, 700f)
                lineTo(363f, 700f)
                lineTo(704f, 358f)
                lineTo(582f, 236f)
                lineTo(240f, 577f)
                lineTo(240f, 700f)
                close()
                moveTo(582f, 397f)
                lineTo(544f, 359f)
                lineTo(582f, 321f)
                lineTo(619f, 358f)
                lineTo(582f, 397f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
            }
        }.build()
        return _DriveFileRename!!
    }

@Suppress("ObjectPropertyName")
private var _DriveFileRename: ImageVector? = null
